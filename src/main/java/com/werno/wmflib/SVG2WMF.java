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
 * Contact the Author at peter at werno dot com
 * Peter Werno
 *
 * SVG2WMF.java
 *
 * Created on: 03-Mar-2010 19:52
 */

package com.werno.wmflib;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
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
    int multiplier = 1;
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

        /**
         * Creates a new instance of StoredFont and presets all properties
         *
         * @param fontFace (String) the font face
         * @param fontSize (int) the font size
         * @param position (int) the position in the object list
         * @param bold (boolean) the bold flag
         * @param italic (boolean) the italic flag
         * @param underlined (boolean) the underlined flag
         */
        StoredFont(String fontFace, int fontSize, int position, boolean bold, boolean italic, boolean underlined) {
            this.fontFace = fontFace;
            this.fontSize = fontSize;
            this.position = position;
            this.bold = bold;
            this.italic = italic;
            this.underlined = underlined;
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
                   (sf.isUnderlined() == this.isUnderlined())))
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
        private static final Set<String> PROPERTIES = Set.of("fill", "stroke", "stroke-width", "stroke-opacity",
                "font-family", "font-size", "font-weight", "visibility", "shape-rendering", "pointer-events");

        /** The basic color names */
        private static final Map<String, Integer> COLOR_NAMES = Map.ofEntries(
                Map.entry("black", 0x000000), Map.entry("silver", 0xC0C0C0), Map.entry("gray", 0x808080),
                Map.entry("white", 0xFFFFFF), Map.entry("maroon", 0x800000), Map.entry("red", 0xFF0000),
                Map.entry("purple", 0x800080), Map.entry("fuchsia", 0xFF00FF), Map.entry("green", 0x008000),
                Map.entry("lime", 0x00FF00), Map.entry("olive", 0x808000), Map.entry("yellow", 0xFFFF00),
                Map.entry("navy", 0x000080), Map.entry("blue", 0x0000FF), Map.entry("teal", 0x008080),
                Map.entry("aqua", 0x00FFFF), Map.entry("orange", 0xFFA500));

        /** Various properties */
        Color fillColor;
        Color color;
        int strokeWidth = 0;
        boolean hidden = false;

        String fontFamily = "arial";
        int fontSize = 8;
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
            if("fill".equals(name))
                this.fillColor = makeColor(value);
            else if("stroke".equals(name))
                this.color = makeColor(value);
            else if("stroke-width".equals(name))
                // Thin lines must not disappear by rounding
                this.strokeWidth = value.matches("0*\\.?0*(px)?") ? 0 : Math.max(1, parseNumber(value));
            else if("font-family".equals(name))
                this.fontFamily = value;
            else if("font-size".equals(name))
                this.fontSize = parseNumber(value);
            else if("font-weight".equals(name)) {
                if("bold".equals(value))
                    this.bold = true;
                else
                    LOG.log(System.Logger.Level.DEBUG, "Ignored style: {0}={1}", name, value);
            }
            else if("visibility".equals(name))
                this.hidden = "hidden".equals(value);
            else if("stroke-opacity".equals(name)) {
                try {
                    double dblVal = Double.parseDouble(value);
                    if(dblVal <= 0.0) this.hidden = true;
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
     * Parses a coordinate or size. As WMF only knows integers, it is rounded.
     *
     * @param value (String) the value, null (missing attribute) means 0
     * @return the number (int)
     */
    static int parseNumber(String value) {
        if(value == null) return 0;

        String number = value.trim();
        if(number.endsWith("px")) number = number.substring(0, number.length() - 2);

        return (int)Math.round(Double.parseDouble(number));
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
     * Selects a given pen from the object list. Creates new, if doesn't exist.
     *
     * @param style (Style) the style
     */
    private void selectPen(Style style) {
        StoredObject so = null;
        if((style.color != null) && (style.strokeWidth > 0))
            so = new StoredObject(style.color, style.strokeWidth, this.objNum);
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
        StoredFont sf = new StoredFont(style.getFontFamily(), style.getFontSize(), this.objNum, style.isBold(), style.isItalic(), style.isUnderlined());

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
            fnt.setHeight((short)sf.getFontSize());

            if(sf.isBold()) fnt.setWeight(Font.WEIGHT_BOLD);
            if(sf.isItalic()) fnt.setItalic(true);
            if(sf.isUnderlined()) fnt.setUnderline(true);

            wmf.addRecord(new CreateFontIndirect(fnt));
            objID = this.objNum++;
        }
        wmf.addRecord(new SelectObject((short)objID));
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
        if("svg".equals(localName)) {
            String size = attrs.getValue("viewBox");
            if(size == null) throw new SAXException("The svg element has no viewBox");

            StringTokenizer sizeSt = new StringTokenizer(size, " ,");
            if(sizeSt.countTokens() != 4) throw new SAXException("Invalid viewBox: " + size);
            int x = parseNumber(sizeSt.nextToken());
            int y = parseNumber(sizeSt.nextToken());
            int width = parseNumber(sizeSt.nextToken());
            int height = parseNumber(sizeSt.nextToken());

            // All coordinates have to fit in 16 bits
            if((x < Short.MIN_VALUE) || (y < Short.MIN_VALUE) || (width <= 0) || (height <= 0) ||
               ((long)x + width > Short.MAX_VALUE) || ((long)y + height > Short.MAX_VALUE))
                throw new SAXException("The viewBox does not fit in a WMF file: " + size);

            // One SVG unit is one point (1/72 inch). The window has the size of the
            // viewBox, so that the drawing fills the whole image.
            wmf.addRecord(new Placeable((short)x, (short)y, (short)(x+width), (short)(y+height), (short)72));
            wmf.addRecord(new Header(wmf));
            wmf.addRecord(new SetMapMode(SetMapMode.MAPMODE_ANISOTROPIC));
            wmf.addRecord(new SetWindowOrg((short)x, (short)y));
            wmf.addRecord(new SetWindowExt((short)width, (short)height));
            wmf.addRecord(new SetBKMode(SetBKMode.BKMODE_TRANSPARENT));
        }
        else if("rect".equals(localName)) {
            int x = parseNumber(attrs.getValue("x")) * this.multiplier;
            int y = parseNumber(attrs.getValue("y")) * this.multiplier;
            int width = parseNumber(attrs.getValue("width")) * this.multiplier;
            int height = parseNumber(attrs.getValue("height")) * this.multiplier;
            Style style = new Style(attrs);

            if(!style.isHidden()) {
                selectPen(style);

                if(style.fillColor != null) {
                    selectFill(style);
                    wmf.addRecord(new Rectangle((short)x, (short)y, (short)(x+width), (short)(y+height)));
                }
                else {
                    wmf.addRecord(new MoveTo((short)x, (short)y));
                    wmf.addRecord(new LineTo((short)(x+width), (short)y));
                    wmf.addRecord(new LineTo((short)(x+width), (short)(y+height)));
                    wmf.addRecord(new LineTo((short)x, (short)(y+height)));
                    wmf.addRecord(new LineTo((short)x, (short)y));
                }
            }
        }
        else if("circle".equals(localName)) {
            int cx = parseNumber(attrs.getValue("cx")) * this.multiplier;
            int cy = parseNumber(attrs.getValue("cy")) * this.multiplier;
            int r = parseNumber(attrs.getValue("r")) * this.multiplier;

            Style style = new Style(attrs);

            if(!style.isHidden()) {
                selectPen(style);
                selectFill(style);
                wmf.addRecord(new Ellipse((short)(cx-r), (short)(cy-r), (short)(cx+r), (short)(cy+r)));
            }
        }
        else if("ellipse".equals(localName)) {
            int cx = parseNumber(attrs.getValue("cx")) * this.multiplier;
            int cy = parseNumber(attrs.getValue("cy")) * this.multiplier;
            int rx = parseNumber(attrs.getValue("rx")) * this.multiplier;
            int ry = parseNumber(attrs.getValue("ry")) * this.multiplier;

            Style style = new Style(attrs);

            if(!style.isHidden()) {
                selectPen(style);
                selectFill(style);
                wmf.addRecord(new Ellipse((short)(cx-rx), (short)(cy-ry), (short)(cx+rx), (short)(cy+ry)));
            }
        }
        else if("line".equals(localName)) {
            int x1 = parseNumber(attrs.getValue("x1")) * this.multiplier;
            int y1 = parseNumber(attrs.getValue("y1")) * this.multiplier;
            int x2 = parseNumber(attrs.getValue("x2")) * this.multiplier;
            int y2 = parseNumber(attrs.getValue("y2")) * this.multiplier;
            Style style = new Style(attrs);

            if((style.color != null) && (style.strokeWidth > 0)) {
                selectPen(style);
                wmf.addRecord(new MoveTo((short)x1, (short)y1));
                wmf.addRecord(new LineTo((short)x2, (short)y2));
            }
        }
        else if("polyline".equals(localName)) {
            Style style = new Style(attrs);
            StringTokenizer pointsSt = new StringTokenizer(attrs.getValue("points"));
            PointS[] points = new PointS[pointsSt.countTokens()];
            for(int i=0; i<points.length; i++) {
                StringTokenizer ptEntry = new StringTokenizer(pointsSt.nextToken(), ",");
                short x = (short)parseNumber(ptEntry.nextToken());
                short y = (short)parseNumber(ptEntry.nextToken());

                points[i] = new PointS(x, y);
            }

            selectPen(style);

            wmf.addRecord(new PolyLine(points));
        }
        else if("polygon".equals(localName)) {
            Style style = new Style(attrs);
            StringTokenizer pointsSt = new StringTokenizer(attrs.getValue("points"));
            PointS[] points = new PointS[pointsSt.countTokens()];
            for(int i=0; i<points.length; i++) {
                StringTokenizer ptEntry = new StringTokenizer(pointsSt.nextToken(), ",");
                short x = (short)parseNumber(ptEntry.nextToken());
                short y = (short)parseNumber(ptEntry.nextToken());

                points[i] = new PointS(x, y);
            }

            selectPen(style);
            selectFill(style);

            wmf.addRecord(new Polygon(points));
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
        if("text".equals(localName)) {
            Style fontStyle = new Style(this.textAttrs);
            if(!fontStyle.hidden) {
                short x = (short)((short)parseNumber(this.textAttrs.getValue("x")) - fontStyle.fontSize / 3);
                short y = (short)((short)parseNumber(this.textAttrs.getValue("y")) - fontStyle.fontSize);
                this.selectFont(fontStyle);
                wmf.addRecord(new TextOut(x, y, this.cData.toString()));
            }
        }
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
