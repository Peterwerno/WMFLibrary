/*
 * WMFLibrary
 * Copyright (C) 2010 Peter Werno
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA 02110-1301 USA
 */
package com.werno.wmflib;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.GZIPOutputStream;

import com.werno.wmflib.records.*;
import com.werno.wmflib.records.Record;
import com.werno.wmflib.records.objects.Font;
import com.werno.wmflib.records.objects.PointS;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;

class SVG2WMFTest {
    private static List<Record> convert(String content) throws IOException, SAXException {
        WMFContainer wmf = new WMFContainer();
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 400 400'>" + content + "</svg>";
        SVG2WMF.convert(new ByteArrayInputStream(svg.getBytes(StandardCharsets.UTF_8)), wmf);

        return wmf.getRecords();
    }

    private static <T extends Record> List<T> find(List<Record> records, Class<T> type) {
        return records.stream().filter(type::isInstance).map(type::cast).toList();
    }

    @Test
    void convertsDrawingToReadableFile() throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (InputStream in = SVG2WMFTest.class.getResourceAsStream("drawing.svg")) {
            SVG2WMF.convert(in, out);
        }

        WMFContainer wmf = new WMFContainer();
        wmf.read(new ByteArrayInputStream(out.toByteArray()));
        List<Record> records = wmf.getRecords();

        assertEquals(2, find(records, com.werno.wmflib.records.Rectangle.class).size());
        assertEquals(2, find(records, Ellipse.class).size());
        assertEquals("Grüße", find(records, TextOut.class).getFirst().getText());
    }

    @Test
    void convertsCompressedFile() throws Exception {
        ByteArrayOutputStream gz = new ByteArrayOutputStream();
        try (GZIPOutputStream out = new GZIPOutputStream(gz);
             InputStream in = SVG2WMFTest.class.getResourceAsStream("drawing.svg")) {
            in.transferTo(out);
        }

        ByteArrayOutputStream plain = new ByteArrayOutputStream();
        try (InputStream in = SVG2WMFTest.class.getResourceAsStream("drawing.svg")) {
            SVG2WMF.convert(in, plain);
        }

        ByteArrayOutputStream result = new ByteArrayOutputStream();
        SVG2WMF.convertgz(new ByteArrayInputStream(gz.toByteArray()), result);
        assertArrayEquals(plain.toByteArray(), result.toByteArray());
    }

    /** Repeated fills were looked up in the list of pens, which selected object 0 */
    @Test
    void reusesTheRightBrush() throws Exception {
        String rect = "<rect x='1' y='1' width='5' height='5' style='fill:#ff0000;stroke:#000000;stroke-width:1'/>";
        List<Record> records = convert(rect + rect);

        assertEquals(1, find(records, CreateBrushIndirect.class).size());
        List<Integer> selected = find(records, SelectObject.class).stream().map(o -> (int)o.getObjectIndex()).toList();
        assertEquals(List.of(0, 1, 0, 1), selected);
    }

    @Test
    void acceptsDecimalsUnitsAndMissingStyle() throws Exception {
        List<Record> records = convert("<rect x='1.4' y='1.6px' width='5' height='5'/>");

        assertEquals("Rectangle (14,16) - (64,66)", find(records, com.werno.wmflib.records.Rectangle.class).getFirst().toString());
    }

    @Test
    void doesNotLoadExternalEntities() throws Exception {
        String svg = "<!DOCTYPE svg [<!ENTITY x SYSTEM '" + SVG2WMFTest.class.getResource("drawing.svg") + "'>]>"
                + "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 9 9'><text x='1' y='1'>[&x;]</text></svg>";
        WMFContainer wmf = new WMFContainer();
        SVG2WMF.convert(new ByteArrayInputStream(svg.getBytes(StandardCharsets.UTF_8)), wmf);

        assertEquals("[]", find(wmf.getRecords(), TextOut.class).getFirst().getText());
    }

    @Test
    void drawingFillsTheImage() throws Exception {
        List<Record> records = convert("");

        assertEquals("Placeable (0,0) - (4000,4000) Twips: 720", records.getFirst().toString());
        assertEquals("SetWindowExt: (4000,4000)", find(records, SetWindowExt.class).getFirst().toString());
    }

    @Test
    void reportsInvalidViewBox() {
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 99999 99999'/>";

        assertThrows(SAXException.class, () -> SVG2WMF.convert(new ByteArrayInputStream(svg.getBytes()), new WMFContainer()));
    }

    // The viewBox of the following tests is 400 x 400, so one SVG unit is 10 WMF units

    private static final String OUTLINE = " fill='none' stroke='black' ";

    private static String points(PolyLine line) {
        StringBuilder result = new StringBuilder();
        for(PointS point : line.getPoints())
            result.append(point.getX()).append(',').append(point.getY()).append(' ');

        return result.toString().trim();
    }

    /** Converts a path that has a single part and returns its points */
    private static String path(String data) throws Exception {
        return points(find(convert("<path" + OUTLINE + "d='" + data + "'/>"), PolyLine.class).getFirst());
    }

    @Test
    void convertsLinesOfPaths() throws Exception {
        assertEquals("100,100 200,100 200,300 50,20", path("M10 10H20V30L5,2"));
        assertEquals("100,100 200,100 200,300 250,320", path("m10 10h10v20l5,2"));
        // Further points after M are lines
        assertEquals("100,100 110,120 130,150", path("m10,10 1,2 2,3"));
        // Numbers without separators
        assertEquals("15,5 -30,10 100,2", path("M1.5.5-3 1L1e1.2"));
    }

    @Test
    void closesPathsAndContinuesAtTheirStart() throws Exception {
        List<Record> records = convert("<path" + OUTLINE + "d='M10 10h10v10zl-5-5'/>");

        assertEquals("100,100 200,100 200,200", points(find(records, Polygon.class).getFirst()));
        assertEquals("100,100 50,50", points(find(records, PolyLine.class).getLast()));
    }

    @Test
    void convertsCurves() throws Exception {
        // Each curve passes the middle at a known point
        assertTrue(path("M0 0C0 40 80 40 80 0").contains(" 400,300 "));
        assertTrue(path("M0 0Q40 40 80 0").contains(" 400,200 "));
        // Smooth curves continue with the mirrored control point
        assertEquals(path("M0 0C0 20 20 20 20 0C20-20 40-20 40 0"), path("M0 0C0 20 20 20 20 0S40-20 40 0"));
        assertEquals(path("M0 0Q10 20 20 0Q30-20 40 0"), path("M0 0q10 20 20 0t20 0"));
    }

    @Test
    void convertsArcs() throws Exception {
        // All four arcs from (40,50) to (50,40) with radius 10
        record Arc(int large, int sweep, int cx, int cy, double degrees) {}
        for(Arc arc : List.of(new Arc(0, 1, 50, 50, 90), new Arc(1, 0, 50, 50, 270),
                              new Arc(0, 0, 40, 40, 90), new Arc(1, 1, 40, 40, 270))) {
            List<Record> records = convert("<path" + OUTLINE + "d='M40 50a10 10 0 " + arc.large + arc.sweep + "10-10'/>");
            PointS[] points = find(records, PolyLine.class).getFirst().getPoints();

            double length = 0;
            for(int i=0; i<points.length; i++) {
                assertEquals(100, Math.hypot(points[i].getX() - arc.cx * 10, points[i].getY() - arc.cy * 10), 1.0);
                if(i > 0) length += Math.hypot(points[i].getX() - points[i-1].getX(), points[i].getY() - points[i-1].getY());
            }
            assertEquals(Math.toRadians(arc.degrees) * 100, length, 5.0);
            assertEquals(500, points[points.length-1].getX());
            assertEquals(400, points[points.length-1].getY());
        }

        // Too small: enlarged until it fits. Without radius: a line
        assertTrue(path("M10 50A1 1 0 0 1 30 50").contains(" 200,400 "));
        assertEquals("100,500 300,500", path("M10 50A0 5 0 0 1 30 50"));
    }

    @Test
    void drawsPathUpToAnError() throws Exception {
        assertEquals("100,100 200,200", path("M10 10L20 20L30"));
        assertEquals("100,100 200,200", path("M10 10L20 20X5"));
        assertTrue(find(convert("<path d='L10 10'/><path d=''/><path/>"), PolyLine.class).isEmpty());
    }

    @Test
    void keepsHolesInPaths() throws Exception {
        String data = "d='M0 0H50V50H0ZM10 10H40V40H10Z'";
        List<Record> records = convert("<path " + data + "/><path fill-rule='evenodd' " + data + "/>");

        assertEquals(2, find(records, PolyPolygon.class).size());
        assertEquals(2, find(records, PolyPolygon.class).getFirst().getPolygons().length);
        assertEquals(List.of(SetPolyFillMode.FILLMODE_WINDING, SetPolyFillMode.FILLMODE_ALTERNATE),
                find(records, SetPolyFillMode.class).stream().map(SetPolyFillMode::getFillMode).toList());
    }

    @Test
    void doesNotOutlineTheGapOfOpenPaths() throws Exception {
        List<Record> records = convert("<path fill='red' stroke='blue' d='M0 0H50V50'/>");
        List<PolyLine> shapes = find(records, PolyLine.class);

        // The area without the blue pen, then the open line with it
        assertInstanceOf(Polygon.class, shapes.getFirst());
        assertEquals(PolyLine.class, shapes.getLast().getClass());
        assertEquals(List.of(Color.RED, Color.BLUE),
                find(records, CreatePenIndirect.class).stream().map(p -> p.getPen().getColor()).toList());
    }

    private static String transformed(String transform) throws Exception {
        return points(find(convert("<polyline" + OUTLINE + "points='10,20 30 40' transform='" + transform + "'/>"),
                PolyLine.class).getFirst());
    }

    @Test
    void convertsTransformations() throws Exception {
        assertEquals("150,200 350,400", transformed("translate(5)"));
        assertEquals("150,260 350,460", transformed("translate(5,6)"));
        assertEquals("200,400 600,800", transformed("scale(2)"));
        assertEquals("200,600 600,1200", transformed("scale(2 3)"));
        assertEquals("-200,100 -400,300", transformed("rotate(90)"));
        assertEquals("100,200 -100,400", transformed("rotate(90,10,20)"));
        assertEquals("300,200 700,400", transformed("skewX(45)"));
        assertEquals("100,300 300,700", transformed("skewY(45)"));
        assertEquals("750,1050 1550,2250", transformed("matrix(1,2,3,4,5,5)"));
        // The last one is applied first
        assertEquals("250,400 650,800", transformed("translate(5) scale(2)"));
        assertEquals("300,400 700,800", transformed("scale(2),translate(5)"));
        // Invalid lists are ignored
        assertEquals("100,200 300,400", transformed("translate(5) turn(3)"));
        assertEquals("100,200 300,400", transformed("rotate(1 2)"));
    }

    @Test
    void groupsPassOnTheirTransformation() throws Exception {
        String line = "<line x1='1' y1='1' x2='2' y2='2' stroke='black'/>";
        List<Record> records = convert("<g transform='translate(10)'><g transform='scale(2)'>" + line + "</g>" + line + "</g>" + line);

        assertEquals(List.of("120,20", "110,10", "10,10"),
                find(records, MoveTo.class).stream().map(m -> m.getX() + "," + m.getY()).toList());
    }

    @Test
    void transformsShapes() throws Exception {
        String rect = "<rect x='10' y='10' width='20' height='10' transform='";
        List<Record> records = convert(rect + "rotate(90 10 10)'/>" + rect + "scale(-1 1)'/>" + rect + "rotate(45)'/>");
        assertEquals(List.of("Rectangle (0,100) - (100,300)", "Rectangle (-300,100) - (-100,200)"),
                find(records, com.werno.wmflib.records.Rectangle.class).stream().map(Object::toString).toList());
        assertEquals("0,141 141,283 71,354 -71,212", points(find(records, Polygon.class).getFirst()));

        // Only what is still a circle may be an ellipse record
        String circle = "<circle cx='50' cy='50' r='10' transform='";
        records = convert(circle + "rotate(30 50 50)'/>" + circle + "rotate(45) scale(2 1)'/>");
        assertEquals("Ellipse (400,400) - (600,600)", find(records, Ellipse.class).getFirst().toString());
        assertEquals(1, find(records, Ellipse.class).size());
        assertEquals(1, find(records, Polygon.class).size());
    }

    @Test
    void scalesPensAndRotatesText() throws Exception {
        List<Record> records = convert("<g transform='scale(3)'><line x2='5' stroke='black' stroke-width='0.5'/></g>"
                + "<text x='50' y='50' font-size='10' transform='rotate(-90 50 50)'>A</text>");

        assertEquals(15, find(records, CreatePenIndirect.class).getFirst().getPen().getWidth());
        Font font = find(records, CreateFontIndirect.class).getFirst().getFont();
        assertEquals(-100, font.getHeight());
        assertEquals(900, font.getEscapement());
    }

    @Test
    void doesNotDrawDefinitions() throws Exception {
        String path = "<path d='M0 0H9V9Z'/>";
        List<Record> records = convert("<defs><g>" + path + "</g></defs><clipPath id='c'>" + path + "</clipPath>" + path);

        assertEquals(1, find(records, Polygon.class).size());
    }

    @Test
    void limitsCoordinatesTo16Bits() throws Exception {
        assertEquals("0,0 32767,-32768", path("M0 0L99999-99999"));
    }

    @Test
    void enlargesOnlySmallDrawings() throws Exception {
        for(String[] test : new String[][] {{"0 0 24 24", "4008"}, {"0 0 5000 1000", "5000"}, {"0 0 1 1", "400"}, {"30000 0 10 10", "10"}}) {
            WMFContainer wmf = new WMFContainer();
            String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='" + test[0] + "'/>";
            SVG2WMF.convert(new ByteArrayInputStream(svg.getBytes()), wmf);

            assertTrue(find(wmf.getRecords(), SetWindowExt.class).getFirst().toString().contains("(" + test[1] + ","));
        }
    }

    private static List<String> pens(List<Record> records) {
        return find(records, CreatePenIndirect.class).stream().map(CreatePenIndirect::getPen)
                .map(p -> String.format("%06x/%d", p.getColor().getRGB() & 0xFFFFFF, p.getWidth())).toList();
    }

    @Test
    void groupsPassOnTheirStyle() throws Exception {
        String line = "<line x2='5'/>";
        List<Record> records = convert("<g stroke='red' stroke-width='2'>" + line
                + "<g style='stroke:blue'>" + line + "<line x2='5' stroke='lime' style='stroke-width:3'/></g></g>"
                // The style ends with the group
                + line);

        assertEquals(List.of("ff0000/20", "0000ff/20", "00ff00/30"), pens(records));
        assertEquals(3, find(records, LineTo.class).size());
    }

    @Test
    void elementsOverrideTheStyleOfTheirGroup() throws Exception {
        List<Record> records = convert("<g fill='none' stroke='red' visibility='hidden' font-weight='bold' font-size='20'>"
                + "<path d='M0 0H9V9Z'/><polygon points='0,0 9,0 9,9'/><polyline points='0,0 9,0'/><line x2='9'/>"
                + "<path d='M0 0H9V9Z' visibility='visible' fill='blue' stroke='none'/>"
                + "<text visibility='visible' font-weight='normal'>A</text><text visibility='visible' font-size='inherit'>B</text></g>");

        assertEquals(1, find(records, PolyLine.class).size());
        assertEquals(List.of("0000ff/1"), pens(records));
        List<Font> fonts = find(records, CreateFontIndirect.class).stream().map(CreateFontIndirect::getFont).toList();
        // 0 is the default weight
        assertEquals(List.of(0, 700), fonts.stream().map(f -> (int)f.getWeight()).toList());
        assertEquals(-200, fonts.getLast().getHeight());
    }

    @Test
    void transparentOutlineKeepsTheFill() throws Exception {
        List<Record> records = convert("<g stroke='red' stroke-opacity='0' fill='blue'><path d='M0 0H9V9Z'/>"
                + "<line x2='5' stroke-opacity='1'/></g>");

        assertEquals(List.of("0000ff/1", "ff0000/10"), pens(records));
    }

    /** The style of typical icons is set in the svg element */
    @Test
    void drawingPassesOnItsStyle() throws Exception {
        WMFContainer wmf = new WMFContainer();
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 400 400' fill='none' stroke='currentColor'"
                + " stroke-width='2' font-size='1em'><path d='M0 0H9V9Z'/></svg>";
        SVG2WMF.convert(new ByteArrayInputStream(svg.getBytes()), wmf);

        assertEquals(List.of("000000/20"), pens(wmf.getRecords()));
        assertEquals(CreateBrushIndirect.BRUSHSTYLE_NULL,
                find(wmf.getRecords(), CreateBrushIndirect.class).getFirst().getLogBrush().getBrushStyle());
    }

    @Test
    void placesTextOnItsBaseline() throws Exception {
        List<Record> records = convert("<text x='20' y='30' font-size='12.5'>A</text><g text-anchor='middle'><text x='5'>B</text>"
                + "<text>C</text><text style='text-anchor:end'>D</text><text text-anchor='start'>E</text></g>");

        TextOut text = find(records, TextOut.class).getFirst();
        assertEquals(200, text.getX());
        assertEquals(300, text.getY());
        assertEquals(-125, find(records, CreateFontIndirect.class).getFirst().getFont().getHeight());
        // Baseline with left, center, right, left; only written when it changes
        assertEquals(List.of(24, 30, 26, 24),
                find(records, SetTextAlign.class).stream().map(a -> (int)a.getAlignmentMode()).toList());
    }

    @Test
    void usesTheFirstFontOfAList() throws Exception {
        List<Record> records = convert("<text font-family=\"'Times New Roman', Georgia, serif\">A</text>"
                + "<text style='font-family:\"Verdana\"'>B</text><text font-family='sans-serif'>C</text>");

        assertEquals(List.of("Times New Roman", "Verdana", "Arial"),
                find(records, CreateFontIndirect.class).stream().map(f -> f.getFont().getFaceName()).toList());
    }
}
