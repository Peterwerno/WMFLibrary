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
 * Pen.java
 *
 * Created on: 08-Mar-2010 21:59
 */

package com.werno.wmflib.records.objects;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Pen object structure
 *
 * @author Peter Werno
 */
public class Pen implements RecordObject {
    /** Pen Style definitions */
    public static final short PENSTYLE_COSMETIC = 0x0000;
    public static final short PENSTYLE_ENDCAP_ROUND = 0x0000;
    public static final short PENSTYLE_JOIN_ROUND = 0x0000;
    public static final short PENSTYLE_SOLID = 0x0000;
    public static final short PENSTYLE_DASH = 0x0001;
    public static final short PENSTYLE_DOT = 0x0002;
    public static final short PENSTYLE_DASHDOT = 0x0003;
    public static final short PENSTYLE_DASHDOTDOT = 0x0004;
    public static final short PENSTYLE_NULL = 0x0005;
    public static final short PENSTYLE_INSIDEFRAME = 0x0006;
    public static final short PENSTYLE_USERSTYLE = 0x0007;
    public static final short PENSTYLE_ALTERNATE = 0x0008;
    public static final short PENSTYLE_ENDCAP_SQUARE = 0x0100;
    public static final short PENSTYLE_ENDCAP_FLAT = 0x0200;
    public static final short PENSTYLE_JOIN_BEVEL = 0x1000;
    public static final short PENSTYLE_JOIN_MITER = 0x2000;

    /** Properties */
    short penStyle;
    int width;
    Color color;

    /**
     * Creates a new (blank) instance of Pen. The properties can subsequently
     * be set via the read method or the property setters
     */
    public Pen() {
        this.penStyle = 0;
        this.width = 0;
        this.color = Color.BLACK;
    }

    /**
     * Creates a new instance of Pen with all properties preset
     *
     * @param penStyle (short) the pen style
     * @param width (int) the pen width
     * @param color (Color) the color
     */
    public Pen(short penStyle, int width, Color color) {
        this.penStyle = penStyle;
        this.width = width;
        this.color = color;
    }

    /**
     * Creates a new instance of Pen and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Pen(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property penStyle
     *
     * @param penStyle (short) new value of property penStyle
     */
    public void setPenStyle(short penStyle) {
        this.penStyle = penStyle;
    }

    /**
     * Getter for property penStyle
     *
     * @return the value of the property penStyle (short)
     */
    public short getPenStyle() {
        return this.penStyle;
    }

    /**
     * Setter for property width
     *
     * @param width (int) new value of property width
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Getter for property width
     *
     * @return the value of the property width (int)
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Setter for property color
     *
     * @param color (Color) new value of property color
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Getter for property color
     *
     * @return the value of the property color (Color)
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Writes the content of the pen object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, penStyle);
        WMFConstants.writeLittleEndian(out, width);
        out.write(0);    // height part is ignored
        out.write(0);
        // For this object, the color is stored r-g-b-zero
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);
    }

    /**
     * Reads the content of a pen object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        this.penStyle = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        // height part (ignored)
        in.read();
        in.read();

        // color in r-g-b-zero mode
        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();

        this.color = new Color(r, g, b);
    }

    /**
     * Returns the size of the pen
     *
     * @return the size (short)
     */
    public short getSize() {
        return 5;
    }
}
