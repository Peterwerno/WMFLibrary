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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.GZIPOutputStream;

import com.werno.wmflib.records.*;
import com.werno.wmflib.records.Record;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;

class SVG2WMFTest {
    private static List<Record> convert(String content) throws IOException, SAXException {
        WMFContainer wmf = new WMFContainer();
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 100 100'>" + content + "</svg>";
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

        assertEquals("Rectangle (1,2) - (6,7)", find(records, com.werno.wmflib.records.Rectangle.class).getFirst().toString());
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

        assertEquals("Placeable (0,0) - (100,100) Twips: 72", records.getFirst().toString());
        assertEquals("SetWindowExt: (100,100)", find(records, SetWindowExt.class).getFirst().toString());
    }

    @Test
    void reportsInvalidViewBox() {
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 99999 99999'/>";

        assertThrows(SAXException.class, () -> SVG2WMF.convert(new ByteArrayInputStream(svg.getBytes()), new WMFContainer()));
    }
}
