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
 *
 * Contact the Author at pwerno at gmx dot de
 * Peter Werno
 *
 * SVG2WMF.java
 *
 * Created on: 03-Mar-2010 19:52
 */

package com.werno.wmflib;

import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.GZIPInputStream;
import org.xml.sax.Attributes;
import javax.xml.XMLConstants;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;

import com.werno.wmflib.records.*;

import com.werno.wmflib.records.objects.Font;
import com.werno.wmflib.records.objects.Pen;
import com.werno.wmflib.records.objects.PointS;

/**
 * This class is a translator between the SVG and the WMF format
 *
 * @author Peter Werno
 */
public class SVG2WMF extends DefaultHandler {
    private static final System.Logger LOG = System.getLogger(SVG2WMF.class.getName());

    /** The target file container */
    private WMFContainer wmf;

    /** Small drawings are enlarged to at least this size, as WMF only knows integers */
    private static final int MIN_RESOLUTION = 4000;

    /** 72 times this number still has to fit in 16 bits */
    private static final int MAX_MULTIPLIER = 400;

    /** How far (in WMF units) lines may be away from the curve they replace */
    private static final double FLATNESS = 0.25;

    /** Elements whose content is not drawn where it is defined */
    private static final Set<String> NOT_DRAWN = Set.of("defs", "symbol", "clipPath", "mask", "marker", "pattern");

    /** WMF units per SVG unit */
    int multiplier = 1;

    /** Transformation from the current element to WMF units, and those of its ancestors */
    private AffineTransform transform = new AffineTransform();
    private final Deque<AffineTransform> transforms = new ArrayDeque<>();

    /** Style of the current element, and those of its ancestors */
    private Style style = new Style(new AttributesImpl());
    private final Deque<Style> styles = new ArrayDeque<>();

    /** Nesting depth inside of an element that is not drawn, 0 = outside */
    private int notDrawnDepth = 0;

    /** The last fill mode written, 0 = none */
    private short fillMode = 0;

    /** The last text alignment written, -1 = none */
    private short textAlign = -1;

    int objNum = 0;
    ArrayList<StoredObject> pens = new ArrayList<StoredObject>();
    ArrayList<StoredObject> fills = new ArrayList<StoredObject>();
    ArrayList<StoredFont> fonts = new ArrayList<StoredFont>();
    StringBuilder cData = new StringBuilder("");
    Attributes textAttrs = null;

    /**
     * This class is used for storing pen and fill information (avoids to
     * add the same style multiple times)
     */
    public static class StoredObject {
        /** Properties*/
        Color color;
        int strokeWidth;
        int position;

        /**
         * Creates a new instance of StoredObject and presets all properties
         *
         * @param color (Color) the color
         * @param strokeWidth (int) the stroke width
         * @param position (int) the position in the object list
         */
        public StoredObject(Color color, int strokeWidth, int position) {
            this.color = color;
            this.strokeWidth = strokeWidth;
            this.position = position;
        }

        /**
         * Returns the color object
         *
         * @return the color (Color)
         */
        public Color getColor() {
            return this.color;
        }

        /**
         * Returns the stroke widht
         *
         * @return the stroke width (int)
         */
        public int getStrokeWidth() {
            return this.strokeWidth;
        }

        /**
         * Returns the position in the object list
         *
         * @return the position (int)
         */
        public int getPosition() {
            return this.position;
        }

        /**
         * Returns a hashcode to make objects comparable in lists
         *
         * @return the hashcode (int)
         */
        @Override
        public int hashCode() {
            return Objects.hash(this.color, this.strokeWidth);
        }

        /**
         * Returns if this object is identical to another one
         *
         * @param oth (Object) the other object
         * @return if the two are identical (boolean)
         */
        @Override
        public boolean equals(Object oth) {
            if((oth != null) && (oth instanceof StoredObject)) {
                StoredObject sp = (StoredObject)oth;

                if(Objects.equals(sp.getColor(), this.color) && (sp.getStrokeWidth() == this.strokeWidth))
                    return true;
            }

            return false;
        }
    }

    /**
     * This class is used for storing font information (avoids to
     * add the same font multiple times)
     */
    public static class StoredFont {
        /** Properties */
        String fontFace;
        int fontSize;
        int position;
        boolean bold;
        boolean italic;
        boolean underlined;
        int angle;

        /**
         * Creates a new instance of StoredFont and presets all properties
         *
         * @param fontFace (String) the font face
         * @param fontSize (int) the font size
         * @param position (int) the position in the object list
         * @param bold (boolean) the bold flag
         * @param italic (boolean) the italic flag
         * @param underlined (boolean) the underlined flag
         * @param angle (int) the rotation (counterclockwise) in tenths of a degree
         */
        StoredFont(String fontFace, int fontSize, int position, boolean bold, boolean italic, boolean underlined, int angle) {
            this.fontFace = fontFace;
            this.fontSize = fontSize;
            this.position = position;
            this.bold = bold;
            this.italic = italic;
            this.underlined = underlined;
            this.angle = angle;
        }

        /**
         * Returns the font face name
         *
         * @return the font face (String)
         */
        public String getFontFace() {
            return this.fontFace;
        }

        /**
         * Returns the font size
         *
         * @return the font size (int)
         */
        public int getFontSize() {
            return this.fontSize;
        }

        /**
         * Returns the position in the object list
         *
         * @return the position (int)
         */
        public int getPosition() {
            return this.position;
        }

        /**
         * Returns the bold flag
         * 
         * @return the bold flag (boolean)
         */
        public boolean isBold() {
            return this.bold;
        }

        /**
         * Returns the italic flag
         *
         * @return the italic flag (boolean)
         */
        public boolean isItalic() {
            return this.italic;
        }

        /**
         * Returns the underlined flag
         *
         * @return the underlined flag (boolean)
         */
        public boolean isUnderlined() {
            return this.underlined;
        }

        /**
         * Returns a hashcode to make objects comparable in lists
         *
         * @return the hashcode (int)
         */
        @Override
        public int hashCode() {
            return (this.fontFace.hashCode() << 8) + this.fontSize;
        }

        /**
         * Returns if this object is identical to another one
         *
         * @param oth (Object) the other object
         * @return if the two are identical (boolean)
         */
        @Override
        public boolean equals(Object oth) {
            if((oth != null) && (oth instanceof StoredFont)) {
                StoredFont sf = (StoredFont)oth;
                if((sf.getFontSize() == this.getFontSize() && (sf.getFontFace().equals(this.fontFace)) &&
                   (sf.isBold() == this.isBold()) && (sf.isItalic() == this.isItalic()) &&
                   (sf.isUnderlined() == this.isUnderlined()) && (sf.angle == this.angle)))
                    return true;
            }

            return false;
        }
    }

    /**
     * A container to parse the style attribute
     */
    public static class Style {
        /** The properties that may also be given as single attributes */
        private static final Set<String> PROPERTIES = Set.of("fill", "fill-rule", "stroke", "stroke-width", "stroke-opacity",
                "font-family", "font-size", "font-weight", "text-anchor", "visibility", "shape-rendering", "pointer-events");

        /** Fonts for the generic names, which WMF does not know */
        private static final Map<String, String> GENERIC_FONTS = Map.of(
                "serif", "Times New Roman", "sans-serif", "Arial", "monospace", "Courier New");

        /** The basic color names */
        private static final Map<String, Integer> COLOR_NAMES = Map.ofEntries(
                Map.entry("black", 0x000000), Map.entry("currentcolor", 0x000000), Map.entry("silver", 0xC0C0C0), Map.entry("gray", 0x808080),
                Map.entry("white", 0xFFFFFF), Map.entry("maroon", 0x800000), Map.entry("red", 0xFF0000),
                Map.entry("purple", 0x800080), Map.entry("fuchsia", 0xFF00FF), Map.entry("green", 0x008000),
                Map.entry("lime", 0x00FF00), Map.entry("olive", 0x808000), Map.entry("yellow", 0xFFFF00),
                Map.entry("navy", 0x000080), Map.entry("blue", 0x0000FF), Map.entry("teal", 0x008080),
                Map.entry("aqua", 0x00FFFF), Map.entry("orange", 0xFFA500));

        /** Various properties */
        Color fillColor;
        Color color;
        int strokeWidth = 0;
        double exactStrokeWidth = 0;
        boolean strokeTransparent = false;
        boolean evenOdd = false;
        boolean hidden = false;

        String fontFamily = "arial";
        int fontSize = 8;
        double exactFontSize = 8;
        short textAlign = SetTextAlign.ALIGNMENT_LEFT;
        boolean bold = false;
        boolean italic = false;
        boolean underlined = false;

        String shapeRendering = null;
        String pointerEvents = null;


        /**
         * Creates a new style object
         *
         * @param style (String) the style string from the attribute
         */
        public Style(String style) {
            parseStyle(style);
        }

        /**
         * Creates a new style object for an element, starting with the SVG
         * defaults (black fill, no stroke). The style attribute has precedence
         * over single attributes like fill="...".
         *
         * @param attrs (Attributes) the attributes of the element
         */
        public Style(Attributes attrs) {
            this.fillColor = Color.BLACK;
            this.strokeWidth = 1;
            this.exactStrokeWidth = 1;

            parseAttributes(attrs);
        }

        /**
         * Creates a new style object for an element inside of another one,
         * starting with the style of the outer element
         *
         * @param parent (Style) the style of the outer element
         * @param attrs (Attributes) the attributes of the element
         */
        Style(Style parent, Attributes attrs) {
            this.fillColor = parent.fillColor;
            this.color = parent.color;
            this.strokeWidth = parent.strokeWidth;
            this.exactStrokeWidth = parent.exactStrokeWidth;
            this.strokeTransparent = parent.strokeTransparent;
            this.evenOdd = parent.evenOdd;
            this.hidden = parent.hidden;
            this.fontFamily = parent.fontFamily;
            this.fontSize = parent.fontSize;
            this.exactFontSize = parent.exactFontSize;
            this.textAlign = parent.textAlign;
            this.bold = parent.bold;
            this.italic = parent.italic;
            this.underlined = parent.underlined;
            this.shapeRendering = parent.shapeRendering;
            this.pointerEvents = parent.pointerEvents;

            parseAttributes(attrs);
        }

        /**
         * Reads the single attributes and then the style attribute
         *
         * @param attrs (Attributes) the attributes of the element
         */
        private void parseAttributes(Attributes attrs) {
            for(int i=0; i<attrs.getLength(); i++) {
                if(PROPERTIES.contains(attrs.getLocalName(i)))
                    setProperty(attrs.getLocalName(i), attrs.getValue(i).trim());
            }

            parseStyle(attrs.getValue("style"));
        }

        /**
         * Returns the fill color
         *
         * @return the fill color (Color)
         */
        public Color getFillColor() {
            return this.fillColor;
        }

        /**
         * Returns the color
         *
         * @return the color (Color)
         */
        public Color getColor() {
            return this.color;
        }

        /**
         * Returns the stroke width
         *
         * @return the stroke width (int)
         */
        public int getStrokeWidth() {
            return this.strokeWidth;
        }

        /**
         * Returns if the object shall be hidden
         *
         * @return the hidden flag (boolean)
         */
        public boolean isHidden() {
            return this.hidden;
        }

        /**
         * Returns the font family
         *
         * @return the font family (String)
         */
        public String getFontFamily() {
            return this.fontFamily;
        }

        /**
         * Returns the font size
         *
         * @return the font size (int)
         */
        public int getFontSize() {
            return this.fontSize;
        }

        /**
         * Returns the bold flag
         *
         * @return the bold flag (boolean)
         */
        public boolean isBold() {
            return this.bold;
        }

        /**
         * Returns the italic flag
         *
         * @return the italic flag (boolean)
         */
        public boolean isItalic() {
            return this.italic;
        }

        /**
         * Returns the underlined flag
         *
         * @return the underlined flag (boolean)
         */
        public boolean isUnderlined() {
            return this.underlined;
        }
        
        /**
         * Returns the shape rendering
         *
         * @return the shape rendering (String)
         */
        public String getShapeRendering() {
            return this.shapeRendering;
        }

        /**
         * Returns the pointer events
         *
         * @return the pointer events (String)
         */
        public String getPointerEvents() {
            return this.pointerEvents;
        }

        /**
         * For a given color description, returns the corresponding color object
         *
         * @param colorString (String) the color description
         * @return the color (Color)
         */
        public static Color makeColor(String colorString) {
            if("none".equals(colorString)) return null;

            // Short form: #rgb is the same as #rrggbb
            if(colorString.matches("#[0-9a-fA-F]{3}"))
                colorString = colorString.replaceAll("[0-9a-fA-F]", "$0$0");
            if(colorString.matches("#[0-9a-fA-F]{6}"))
                return new Color(Integer.parseInt(colorString.substring(1), 16));

            Integer rgb = COLOR_NAMES.get(colorString.toLowerCase(Locale.ROOT));
            if(rgb == null) {
                LOG.log(System.Logger.Level.WARNING, "Unsupported color: {0}", colorString);
                return null;
            }

            return new Color(rgb);
        }

        /**
         * parses the style string into the properties
         *
         * @param style (String) the style string
         */
        public void parseStyle(String style) {
            // The style attribute is optional
            if(style == null) return;

            StringTokenizer styleSt = new StringTokenizer(style, ";");

            while(styleSt.hasMoreElements()) {
                String currStyle = styleSt.nextToken();

                StringTokenizer currStyleSt = new StringTokenizer(currStyle, ":");

                if(currStyleSt.countTokens() < 2) continue;

                String name = currStyleSt.nextToken().trim();
                String value = currStyleSt.nextToken().trim();

                setProperty(name, value);
            }
        }

        /**
         * Sets a single property
         *
         * @param name (String) the name
         * @param value (String) the value
         */
        private void setProperty(String name, String value) {
            // The value of the outer element is already set
            if("inherit".equals(value)) return;

            try {
                applyProperty(name, value);
            }
            catch (NumberFormatException nfe) {
                LOG.log(System.Logger.Level.WARNING, "Unsupported value: {0}={1}", name, value);
            }
        }

        /**
         * Returns the first font of a list, as WMF only knows a single one
         *
         * @param families (String) the list, names may be in quotes
         * @return the name of the font (String)
         */
        private static String firstFont(String families) {
            String name = families.split(",", 2)[0].replaceAll("[\"']", "").trim();

            return GENERIC_FONTS.getOrDefault(name.toLowerCase(Locale.ROOT), name);
        }

        private void applyProperty(String name, String value) {
            if("fill".equals(name))
                this.fillColor = makeColor(value);
            else if("stroke".equals(name))
                this.color = makeColor(value);
            else if("fill-rule".equals(name))
                this.evenOdd = "evenodd".equals(value);
            else if("stroke-width".equals(name)) {
                this.exactStrokeWidth = parseDouble(value);
                // Thin lines must not disappear by rounding
                this.strokeWidth = (this.exactStrokeWidth == 0) ? 0 : Math.max(1, parseNumber(value));
            }
            else if("font-family".equals(name))
                this.fontFamily = firstFont(value);
            else if("text-anchor".equals(name))
                this.textAlign = switch(value) {
                    case "middle" -> SetTextAlign.ALIGNMENT_CENTER;
                    case "end" -> SetTextAlign.ALIGNMENT_RIGHT;
                    default -> SetTextAlign.ALIGNMENT_LEFT;
                };
            else if("font-size".equals(name)) {
                this.exactFontSize = parseDouble(value);
                this.fontSize = parseNumber(value);
            }
            else if("font-weight".equals(name)) {
                if("bold".equals(value))
                    this.bold = true;
                else if("normal".equals(value))
                    this.bold = false;
                else
                    LOG.log(System.Logger.Level.DEBUG, "Ignored style: {0}={1}", name, value);
            }
            else if("visibility".equals(name))
                this.hidden = "hidden".equals(value);
            else if("stroke-opacity".equals(name)) {
                try {
                    double dblVal = Double.parseDouble(value);
                    this.strokeTransparent = (dblVal <= 0.0);
                }
                catch (Exception e) {}
            }
            else if("shape-rendering".equals(name))
                this.shapeRendering = value;
            else if("pointer-events".equals(name))
                this.pointerEvents = value;
            else
                LOG.log(System.Logger.Level.DEBUG, "Ignored style: {0}={1}", name, value);
        }
    }

    /**
     * Parses a coordinate or size and rounds it
     *
     * @param value (String) the value, null (missing attribute) means 0
     * @return the number (int)
     */
    static int parseNumber(String value) {
        return (int)Math.round(parseDouble(value));
    }

    /**
     * Parses a coordinate or size
     *
     * @param value (String) the value, null (missing attribute) means 0
     * @return the number (double)
     */
    static double parseDouble(String value) {
        if(value == null) return 0;

        String number = value.trim();
        if(number.endsWith("px")) number = number.substring(0, number.length() - 2);

        return Double.parseDouble(number);
    }

    /**
     * Creates a new instance of SVG2WMF
     *
     * @param wmf (WMFContainer) the container to write the wmf to
     */
    public SVG2WMF(WMFContainer wmf) {
        this.wmf = wmf;
    }

    /**
     * Returns if the outline of an element is visible
     *
     * @param style (Style) the style
     * @return if there is an outline (boolean)
     */
    private static boolean hasStroke(Style style) {
        return (style.color != null) && (style.exactStrokeWidth > 0) && !style.strokeTransparent;
    }

    /**
     * Returns the size of one unit of the current element in WMF units. If the
     * directions are scaled differently, this is the (geometric) mean.
     *
     * @return the scale (double)
     */
    private double getScale() {
        return Math.sqrt(Math.abs(transform.getDeterminant()));
    }

    /**
     * Returns if horizontal and vertical lines stay horizontal or vertical
     * with the current transformation
     *
     * @return if there is no rotation (except by 90 degrees) or skew (boolean)
     */
    private boolean isAxisAligned() {
        double limit = getScale() * 1e-9;

        return ((Math.abs(transform.getShearX()) <= limit) && (Math.abs(transform.getShearY()) <= limit)) ||
               ((Math.abs(transform.getScaleX()) <= limit) && (Math.abs(transform.getScaleY()) <= limit));
    }

    /**
     * Rounds a coordinate and limits it to the 16 bits of a WMF file
     *
     * @param value (double) the coordinate in WMF units
     * @return the coordinate (short)
     */
    private static short toShort(double value) {
        return (short)Math.clamp(Math.round(value), Short.MIN_VALUE, Short.MAX_VALUE);
    }

    /**
     * Converts a point of the current element to WMF units
     *
     * @param x (double) the x coordinate
     * @param y (double) the y coordinate
     * @return the point (PointS)
     */
    private PointS toPoint(double x, double y) {
        Point2D point = transform.transform(new Point2D.Double(x, y), null);

        return new PointS(toShort(point.getX()), toShort(point.getY()));
    }

    /**
     * Converts the points of a polygon or polyline to WMF units
     *
     * @param value (String) the points attribute
     * @return the points (PointS[])
     */
    private PointS[] toPoints(String value) {
        double[] numbers = SVGData.parseNumbers(value);
        PointS[] points = new PointS[numbers.length / 2];
        for(int i=0; i<points.length; i++)
            points[i] = toPoint(numbers[2*i], numbers[2*i+1]);

        return points;
    }

    /**
     * Writes the fill mode for polygons, if it differs from the current one
     *
     * @param style (Style) the style
     */
    private void selectFillMode(Style style) {
        short mode = style.evenOdd ? SetPolyFillMode.FILLMODE_ALTERNATE : SetPolyFillMode.FILLMODE_WINDING;
        if(mode != this.fillMode) {
            wmf.addRecord(new SetPolyFillMode(mode));
            this.fillMode = mode;
        }
    }

    /**
     * Writes the text alignment, if it differs from the current one. The
     * vertical position is always the baseline, as in SVG.
     *
     * @param style (Style) the style
     */
    private void selectTextAlign(Style style) {
        short align = (short)(SetTextAlign.ALIGNMENT_BASELINE | style.textAlign);
        if(align != this.textAlign) {
            wmf.addRecord(new SetTextAlign(align));
            this.textAlign = align;
        }
    }

    /** A part of a path, already converted to lines */
    private record SubPath(PointS[] points, boolean closed) {}

    /**
     * Converts a path to lines in WMF units
     *
     * @param path (Path2D) the path
     * @return the parts of the path with at least two points (List)
     */
    private List<SubPath> flatten(Path2D path) {
        List<SubPath> subPaths = new ArrayList<>();
        List<PointS> points = new ArrayList<>();
        double[] coords = new double[6];

        for(PathIterator it = path.getPathIterator(transform, FLATNESS); !it.isDone(); it.next()) {
            int type = it.currentSegment(coords);

            if(type == PathIterator.SEG_CLOSE) {
                addSubPath(subPaths, points, true);
                points.clear();
                continue;
            }
            if(type == PathIterator.SEG_MOVETO) {
                addSubPath(subPaths, points, false);
                points.clear();
            }

            PointS point = new PointS(toShort(coords[0]), toShort(coords[1]));
            // The second point is always kept, a line without length is a dot
            if((points.size() < 2) || !samePoint(points.getLast(), point))
                points.add(point);
        }
        addSubPath(subPaths, points, false);

        return subPaths;
    }

    private static void addSubPath(List<SubPath> subPaths, List<PointS> points, boolean closed) {
        // Closing the path already leads back to the start
        if(closed && (points.size() > 2) && samePoint(points.getFirst(), points.getLast()))
            points.removeLast();
        if(points.size() < 2) return;
        if(points.size() > 0xFFFF) {
            LOG.log(System.Logger.Level.WARNING, "Ignored a path with too many points: {0}", points.size());
            return;
        }

        subPaths.add(new SubPath(points.toArray(PointS[]::new), closed && (points.size() > 2)));
    }

    private static boolean samePoint(PointS a, PointS b) {
        return (a.getX() == b.getX()) && (a.getY() == b.getY());
    }

    /**
     * Draws a path
     *
     * @param path (Path2D) the path in the coordinates of the current element
     * @param style (Style) the style
     */
    private void drawPath(Path2D path, Style style) {
        List<SubPath> subPaths = flatten(path);
        boolean stroke = hasStroke(style);
        // Closed parts can be filled and outlined with one record. The outline
        // of open parts has a gap, so that it has to be drawn separately.
        boolean together = stroke && subPaths.stream().allMatch(SubPath::closed);

        if(style.fillColor != null) {
            PointS[][] areas = subPaths.stream().map(SubPath::points).filter(p -> p.length > 2).toArray(PointS[][]::new);
            if(areas.length > 0) {
                Style fillStyle = style;
                if(stroke && !together) {
                    fillStyle = new Style((String)null);
                    fillStyle.fillColor = style.fillColor;
                }
                selectPen(fillStyle);
                selectFill(style);
                selectFillMode(style);
                wmf.addRecord((areas.length == 1) ? new Polygon(areas[0]) : new PolyPolygon(areas));
            }
            if(together) return;
        }

        if(stroke && !subPaths.isEmpty()) {
            selectPen(style);
            if(subPaths.stream().anyMatch(SubPath::closed)) selectFill(new Style((String)null));
            for(SubPath subPath : subPaths)
                wmf.addRecord(subPath.closed() ? new Polygon(subPath.points()) : new PolyLine(subPath.points()));
        }
    }

    /**
     * Draws a circle or an ellipse
     *
     * @param cx (double) the x coordinate of the center
     * @param cy (double) the y coordinate of the center
     * @param rx (double) the horizontal radius
     * @param ry (double) the vertical radius
     * @param style (Style) the style
     */
    private void drawEllipse(double cx, double cy, double rx, double ry, Style style) {
        // The size of the result, also right for a rotated circle
        double width = Math.hypot(transform.getScaleX() * rx, transform.getShearX() * ry);
        double height = Math.hypot(transform.getShearY() * rx, transform.getScaleY() * ry);
        boolean staysCircle = (rx == ry) &&
                (Math.abs(transform.getScaleX() * transform.getShearY() + transform.getShearX() * transform.getScaleY())
                        <= Math.abs(transform.getDeterminant()) * 1e-9) &&
                (Math.abs(width - height) <= width * 1e-9);

        if(isAxisAligned() || staysCircle) {
            Point2D center = transform.transform(new Point2D.Double(cx, cy), null);
            selectPen(style);
            selectFill(style);
            wmf.addRecord(new Ellipse(toShort(center.getX() - width), toShort(center.getY() - height),
                    toShort(center.getX() + width), toShort(center.getY() + height)));
        }
        else
            drawPath(new Path2D.Double(new Ellipse2D.Double(cx - rx, cy - ry, 2 * rx, 2 * ry)), style);
    }

    /**
     * Selects a given pen from the object list. Creates new, if doesn't exist.
     *
     * @param style (Style) the style
     */
    private void selectPen(Style style) {
        StoredObject so = null;
        if(hasStroke(style))
            so = new StoredObject(style.color, Math.clamp(Math.round(style.exactStrokeWidth * getScale()), 1, Short.MAX_VALUE), this.objNum);
        else
            so = new StoredObject(style.fillColor, 1, this.objNum);

        int objID = 0;

        if(this.pens.contains(so)) {
            for(int i=0; i<pens.size(); i++) {
                StoredObject sp = pens.get(i);
                if(sp.equals(so)) {
                    objID = sp.getPosition();
                    break;
                }
            }
        }
        else {
            pens.add(so);
            if(so.getColor() == null)
                wmf.addRecord(new CreatePenIndirect(Pen.PENSTYLE_NULL, (short)0, Color.BLACK));
            else
                wmf.addRecord(new CreatePenIndirect(Pen.PENSTYLE_SOLID, (short)so.getStrokeWidth(), so.getColor()));
            objID = this.objNum++;
        }
        wmf.addRecord(new SelectObject((short)objID));
    }

    /**
     * Selects a given pattern from the object list. Creates new, if doesn't exist.
     *
     * @param style (Style) the style
     */
    private void selectFill(Style style) {
        StoredObject sf = new StoredObject(style.fillColor, 0, this.objNum);

        int objID = 0;

        if(this.fills.contains(sf)) {
            for(int i=0; i<fills.size(); i++) {
                StoredObject sp = fills.get(i);
                if(sp.equals(sf)) {
                    objID = sp.getPosition();
                    break;
                }
            }
        }
        else {
            fills.add(sf);
            if(style.fillColor == null)
                wmf.addRecord(new CreateBrushIndirect(CreateBrushIndirect.BRUSHSTYLE_NULL, Color.BLACK, CreateBrushIndirect.HATCHSTYLE_HORIZONTAL));
            else
                wmf.addRecord(new CreateBrushIndirect(CreateBrushIndirect.BRUSHSTYLE_SOLID, style.fillColor, CreateBrushIndirect.HATCHSTYLE_HORIZONTAL));
            objID = this.objNum++;
        }
        wmf.addRecord(new SelectObject((short)objID));
    }

    /**
     * Selects a given font from the object list. Creates new, if doesn't exist.
     *
     * @param style (Style) the style
     */
    private void selectFont(Style style) {
        // SVG rotates clockwise, WMF counterclockwise
        double degrees = -Math.toDegrees(Math.atan2(transform.getShearY(), transform.getScaleX()));
        int angle = Math.floorMod(Math.round(degrees * 10), 3600);
        int size = Math.clamp(Math.round(style.exactFontSize * getScale()), 1, Short.MAX_VALUE);
        StoredFont sf = new StoredFont(style.getFontFamily(), size, this.objNum, style.isBold(), style.isItalic(), style.isUnderlined(), angle);

        int objID = 0;

        if(this.fonts.contains(sf)) {
            for(int i=0; i<fonts.size(); i++) {
                StoredFont sp = fonts.get(i);
                if(sp.equals(sf)) {
                    objID = sp.getPosition();
                    break;
                }
            }
        }
        else {
            fonts.add(sf);
            Font fnt = new Font();
            fnt.setFaceName(sf.getFontFace());
            // A positive height would include the space above and below the letters
            fnt.setHeight((short)-sf.getFontSize());
            fnt.setEscapement((short)sf.angle);
            fnt.setOrientation((short)sf.angle);

            if(sf.isBold()) fnt.setWeight(Font.WEIGHT_BOLD);
            if(sf.isItalic()) fnt.setItalic(true);
            if(sf.isUnderlined()) fnt.setUnderline(true);

            wmf.addRecord(new CreateFontIndirect(fnt));
            objID = this.objNum++;
        }
        wmf.addRecord(new SelectObject((short)objID));
    }

    /**
     * Writes the headers and the size of the drawing
     *
     * @param viewBox (String) the viewBox attribute of the svg element
     * @throws SAXException
     */
    private void startDrawing(String viewBox) throws SAXException {
        if(viewBox == null) throw new SAXException("The svg element has no viewBox");

        double[] box = SVGData.parseNumbers(viewBox);
        if(box.length != 4) throw new SAXException("Invalid viewBox: " + viewBox);
        double x = box[0];
        double y = box[1];
        double width = box[2];
        double height = box[3];

        // All coordinates have to fit in 16 bits
        if((x < Short.MIN_VALUE) || (y < Short.MIN_VALUE) || (width <= 0) || (height <= 0) ||
           (x + width > Short.MAX_VALUE) || (y + height > Short.MAX_VALUE))
            throw new SAXException("The viewBox does not fit in a WMF file: " + viewBox);

        double farthest = Math.max(Math.max(Math.abs(x), Math.abs(y)), Math.max(Math.abs(x + width), Math.abs(y + height)));
        double needed = Math.min(Math.ceil(MIN_RESOLUTION / Math.max(width, height)), MAX_MULTIPLIER);
        this.multiplier = (int)Math.max(1, Math.min(needed, Math.floor(Short.MAX_VALUE / farthest)));
        this.transform = new AffineTransform(this.transform);
        this.transform.preConcatenate(AffineTransform.getScaleInstance(this.multiplier, this.multiplier));

        short left = toShort(x * this.multiplier);
        short top = toShort(y * this.multiplier);
        short right = toShort((x + width) * this.multiplier);
        short bottom = toShort((y + height) * this.multiplier);
        if((right <= left) || (bottom <= top))
            throw new SAXException("The viewBox is too small for a WMF file: " + viewBox);

        // One SVG unit is one point (1/72 inch). The window has the size of the
        // viewBox, so that the drawing fills the whole image.
        wmf.addRecord(new Placeable(left, top, right, bottom, (short)(72 * this.multiplier)));
        wmf.addRecord(new Header(wmf));
        wmf.addRecord(new SetMapMode(SetMapMode.MAPMODE_ANISOTROPIC));
        wmf.addRecord(new SetWindowOrg(left, top));
        wmf.addRecord(new SetWindowExt((short)Math.min(right - left, Short.MAX_VALUE), (short)Math.min(bottom - top, Short.MAX_VALUE)));
        wmf.addRecord(new SetBKMode(SetBKMode.BKMODE_TRANSPARENT));
    }

    /**
     * This method is called when a new element is started in the xml file.
     * For most elements, some record can be written to the wmf directly.
     *
     * @param uri (String) the uri
     * @param localName (String) the element's (local) name
     * @param qName (String) the element's qName
     * @param attrs (Attributes) attributes
     * @throws SAXException
     */
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attrs) throws SAXException {
        // Every element has its own transformation and style, endElement restores the old ones
        this.transforms.push(this.transform);
        this.styles.push(this.style);

        if((this.notDrawnDepth > 0) || NOT_DRAWN.contains(localName)) {
            this.notDrawnDepth++;
            return;
        }

        this.style = new Style(this.style, attrs);

        if(attrs.getValue("transform") != null) {
            this.transform = new AffineTransform(this.transform);
            this.transform.concatenate(SVGData.parseTransform(attrs.getValue("transform")));
        }

        if("svg".equals(localName)) {
            startDrawing(attrs.getValue("viewBox"));
        }
        else if(this.transform.getDeterminant() == 0) {
            // Something scaled to nothing is not visible
            LOG.log(System.Logger.Level.DEBUG, "Ignored element without size: {0}", localName);
        }
        else if("rect".equals(localName)) {
            double x = parseDouble(attrs.getValue("x"));
            double y = parseDouble(attrs.getValue("y"));
            double width = parseDouble(attrs.getValue("width"));
            double height = parseDouble(attrs.getValue("height"));

            if(!style.isHidden()) {
                if(isAxisAligned()) {
                    PointS a = toPoint(x, y);
                    PointS b = toPoint(x + width, y + height);
                    short left = (short)Math.min(a.getX(), b.getX());
                    short top = (short)Math.min(a.getY(), b.getY());
                    short right = (short)Math.max(a.getX(), b.getX());
                    short bottom = (short)Math.max(a.getY(), b.getY());

                    selectPen(style);

                    if(style.fillColor != null) {
                        selectFill(style);
                        wmf.addRecord(new Rectangle(left, top, right, bottom));
                    }
                    else {
                        wmf.addRecord(new MoveTo(left, top));
                        wmf.addRecord(new LineTo(right, top));
                        wmf.addRecord(new LineTo(right, bottom));
                        wmf.addRecord(new LineTo(left, bottom));
                        wmf.addRecord(new LineTo(left, top));
                    }
                }
                else
                    drawPath(new Path2D.Double(new Rectangle2D.Double(x, y, width, height)), style);
            }
        }
        else if("circle".equals(localName)) {
            double r = parseDouble(attrs.getValue("r"));

            if(!style.isHidden())
                drawEllipse(parseDouble(attrs.getValue("cx")), parseDouble(attrs.getValue("cy")), r, r, style);
        }
        else if("ellipse".equals(localName)) {

            if(!style.isHidden())
                drawEllipse(parseDouble(attrs.getValue("cx")), parseDouble(attrs.getValue("cy")),
                        parseDouble(attrs.getValue("rx")), parseDouble(attrs.getValue("ry")), style);
        }
        else if("path".equals(localName)) {

            if(!style.isHidden())
                drawPath(SVGData.parsePath(attrs.getValue("d")), style);
        }
        else if("line".equals(localName)) {
            PointS from = toPoint(parseDouble(attrs.getValue("x1")), parseDouble(attrs.getValue("y1")));
            PointS to = toPoint(parseDouble(attrs.getValue("x2")), parseDouble(attrs.getValue("y2")));

            if(!style.isHidden() && hasStroke(style)) {
                selectPen(style);
                wmf.addRecord(new MoveTo(from.getX(), from.getY()));
                wmf.addRecord(new LineTo(to.getX(), to.getY()));
            }
        }
        else if("polyline".equals(localName)) {
            PointS[] points = toPoints(attrs.getValue("points"));

            if(!style.isHidden() && (points.length > 1)) {
                selectPen(style);
                wmf.addRecord(new PolyLine(points));
            }
        }
        else if("polygon".equals(localName)) {

            PointS[] points = toPoints(attrs.getValue("points"));

            if(!style.isHidden() && (points.length > 1)) {
                selectPen(style);
                selectFill(style);
                selectFillMode(style);
                wmf.addRecord(new Polygon(points));
            }
        }
        else if("text".equals(localName)) {
            // The parser reuses the attributes object, so a copy is needed
            this.textAttrs = new AttributesImpl(attrs);
            this.cData = new StringBuilder("");
        }
        else {
            LOG.log(System.Logger.Level.DEBUG, "Ignored element: {0}", localName);
        }
    }

    /**
     * This is called when an element is completed in the xml file.
     * For text elements, this is necessary to catch, because the text's actual
     * context is in PCDATA.
     *
     * @param uri (String) the uri
     * @param localName (String) the element's (local) name
     * @param qName (String) the element's qName
     * @throws SAXException
     */
    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if(this.notDrawnDepth > 0)
            this.notDrawnDepth--;
        else if("text".equals(localName) && (this.textAttrs != null)) {
            Style fontStyle = this.style;
            if(!fontStyle.hidden) {
                PointS position = toPoint(parseDouble(this.textAttrs.getValue("x")), parseDouble(this.textAttrs.getValue("y")));
                this.selectFont(fontStyle);
                this.selectTextAlign(fontStyle);
                wmf.addRecord(new TextOut(position.getX(), position.getY(), this.cData.toString()));
            }
            this.textAttrs = null;
        }

        this.transform = this.transforms.pop();
        this.style = this.styles.pop();
    }

    /**
     * When the parser comes across CData, this method will be called
     *
     * @param c (char[]) the character data content
     * @param start (int) where to start in the array
     * @param length (int) how many characters are concerned
     * @throws SAXException
     */
    @Override
    public void characters(char[] c, int start, int length) throws SAXException {
        for(int i=0; i<length; i++) {
            char ch = c[i+start];
            if((ch != 13) && (ch != 10))
                this.cData.append(ch);
        }
    }

    /**
     * When the parsing of the SVG has finished, add the EOF record and that's
     * it.
     */
    @Override
    public void endDocument() {
        wmf.addRecord(new EOF());
    }


    /**
     * Creates the XML parser. SVG files often contain a DOCTYPE, so it is
     * accepted, but nothing external (DTDs, entities) is ever loaded.
     *
     * @return the parser (XMLReader)
     * @throws SAXException
     */
    private static XMLReader createXMLReader() throws SAXException {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

            return factory.newSAXParser().getXMLReader();
        }
        catch (ParserConfigurationException pce) {
            throw new SAXException("Unable to create the XML parser", pce);
        }
    }

    /**
     * Converts a SVG to a WMF with given source input stream and destination
     * WMFContainer
     *
     * @param svgStream (InputStream) the source data as a stream
     * @param wmfStream (WMFContainer) the wmf container to generate the wmf in
     * @throws IOException
     * @throws SAXException
     */
    public static void convert(InputStream svgStream, WMFContainer wmfStream) throws IOException, SAXException {
        SVG2WMF myGen = new SVG2WMF(wmfStream);
        org.xml.sax.InputSource is = new org.xml.sax.InputSource(svgStream);
        XMLReader myParser = createXMLReader();
        myParser.setContentHandler(myGen);
        myParser.parse(is);
    }

    /**
     * Converts a SVG to a WMF with a given source input stream and a
     * destination output stream
     *
     * @param svgStream (InputStream) the source data as a stream
     * @param wmfStream (OutputStream) the stream to write the wmf to
     * @throws IOException
     * @throws SAXException
     */
    public static void convert(InputStream svgStream, OutputStream wmfStream) throws IOException, SAXException {
        WMFContainer myContainer = new WMFContainer();

        convert(svgStream, myContainer);

        myContainer.write(wmfStream);
    }

    /**
     * Converts a SVG to a WMF with a given zipped source stream and a
     * destination output stream
     *
     * @param svgGZStream (InputStream) the source data in a gziped stream
     * @param wmfStream (OutputStream) the stream to write the wmf to
     * @throws IOException
     * @throws SAXException
     */
    public static void convertgz(InputStream svgGZStream, OutputStream wmfStream) throws IOException, SAXException {
        GZIPInputStream gzs = new GZIPInputStream(svgGZStream);

        convert(gzs, wmfStream);
    }
}
