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
 * CreateBrushIndirect.java
 *
 * Created on: 21-Feb-2010 10:01
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Create Brush Indirect record
 *
 * @author Peter Werno
 */
public class CreateBrushIndirect extends ObjectRecord implements Record {
    /** Definitions for the brush styles */
    public static final short BRUSHSTYLE_SOLID = 0x0000;
    public static final short BRUSHSTYLE_NULL = 0x0001;
    public static final short BRUSHSTYLE_HATCHED = 0x0002;
    public static final short BRUSHSTYLE_PATTERN = 0x0003;
    public static final short BRUSHSTYLE_INDEXED = 0x0004;
    public static final short BRUSHSTYLE_DIBPATTERN = 0x0005;
    public static final short BRUSHSTYLE_DIBPATTERNPT = 0x0006;
    public static final short BRUSHSTYLE_PATTERN8X8 = 0x0007;
    public static final short BRUSHSTYLE_DIBPATTERN8x8 = 0x0008;
    public static final short BRUSHSTYLE_MONOPATTERN = 0x0009;

    /** Definitions for the brush hatch style */
    public static final short HATCHSTYLE_HORIZONTAL = 0x0000;
    public static final short HATCHSTYLE_VERTICAL = 0x0001;
    public static final short HATCHSTYLE_FDIAGONAL = 0x0002;
    public static final short HATCHSTYLE_BDIAGONAL = 0x0003;
    public static final short HATCHSTYLE_CROSS = 0x0004;
    public static final short HATCHSTYLE_DIAGCROSS = 0x0005;

    /** Properties */
    private short brushStyle;
    private Color color;
    private short hatchStyle;

    /**
     * Creates a new (blank) instance of CreateBrushIndirect. The properties
     * can then be set via the read method or the property setters.
     */
    public CreateBrushIndirect() {
        this.brushStyle = 0;
        this.color = Color.BLACK;
        this.hatchStyle = 0;
    }

    /**
     * Creates a new instance of CreateBrushIndirect
     *
     * @param brushStyle (short) the brush style
     */
    public CreateBrushIndirect(short brushStyle, Color color, short hatchStyle) {
        this.brushStyle = brushStyle;
        this.color = color;
        this.hatchStyle = hatchStyle;
    }

    /**
     * Creates a new instance of CreateBrushIndirect and reads all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CreateBrushIndirect(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property brushStyle
     *
     * @param brushStyle (short) new value of the property brushStyle
     */
    public void setBrushStyle(short brushStyle) {
        this.brushStyle = brushStyle;
    }

    /**
     * Getter for property brushStyle
     *
     * @return the value of the property brushStyle (short)
     */
    public short getBrushStyle() {
        return this.brushStyle;
    }

    /**
     * Setter for property color
     *
     * @param color (Color) new value of the property color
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
     * Setter for property hatchStyle
     *
     * @param hatchStyle (short) new value of the property hatchStyle
     */
    public void setHatchStyle(short hatchStyle) {
        this.hatchStyle = hatchStyle;
    }

    /**
     * Getter for property hatchStyle
     *
     * @return the value of the property hatchStyle (short)
     */
    public short getHatchStyle() {
        return this.hatchStyle;
    }

    /**
     * Writes the createbrushindirect record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEBRUSHINDIRECT);
        WMFConstants.writeLittleEndian(out, brushStyle);
        // Here, the color is provided r-g-b-zero
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);
        WMFConstants.writeLittleEndian(out, hatchStyle);
    }

    /**
     * Reads the createbrushindirect record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.brushStyle = WMFConstants.readLittleEndianShort(in);

        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();
        this.color = new Color(r, g, b);

        this.hatchStyle = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize() {
        return 0x0007;
    }

    /**
     * Returns the content of the createbrushindirect record in a human readable
     * format
     *
     * @return the content (String)
     */
    public String toString() {
        return "CreateBrushIndirect brushstyle: " + this.brushStyle + " color (" + this.color.toString() + "), hatchstyle: " + this.hatchStyle;
    }
}
