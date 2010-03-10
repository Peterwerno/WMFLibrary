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
 * ExtFloodFill.java
 *
 * Created on: 23-Feb-2010 21:10
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class flood fills at a given point
 *
 * @author Peter Werno
 */
public class ExtFloodFill extends ShapeRecord implements Record {
    /** Definitions for mode */
    public static final short MODE_FLOODFILLBORDER = 0x0000;
    public static final short MODE_FLOODFILLSURFACE = 0x0001;

    /** Properties */
    short x;
    short y;
    Color color;
    short mode;

    /**
     * Creates a new (blank) instance of ExtFloodFill. The properties can then
     * be set via the read method or the property setters.
     */
    public ExtFloodFill() {
        this.x = 0;
        this.y = 0;
        this.mode = MODE_FLOODFILLBORDER;
        this.color = Color.WHITE;
    }

    /**
     * Creates a new instance of ExtFloodFill with position and color preset
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     * @param color (Color) the fill color
     */
    public ExtFloodFill(short x, short y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.mode = MODE_FLOODFILLBORDER;
    }

    /**
     * Creates a new instance of ExtFloodFill with all properties preset
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     * @param color (Color) the fill color
     * @param mode (short) the mode (see definitions above)
     */
    public ExtFloodFill(short x, short y, Color color, short mode) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.mode = mode;
    }

    /**
     * Creates a new instance of ExtFloodFill and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public ExtFloodFill(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property x
     *
     * @param x (short) new value of the property x
     */
    public void setX(short x) {
        this.x = x;
    }

    /**
     * Getter for property x
     *
     * @return the value of the property x (short)
     */
    public short getX() {
        return this.x;
    }

    /**
     * Setter for property y
     *
     * @param y (short) new value of the property y
     */
    public void setY(short y) {
        this.y = y;
    }

    /**
     * Getter for property y
     *
     * @return the value of the property y (short)
     */
    public short getY() {
        return this.y;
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
     * Setter for property mode
     *
     * @param mode (short) new value of the property mode
     */
    public void setMode(short mode) {
        this.mode = mode;
    }

    /**
     * Getter for property mode
     *
     * @return the value of the property mode (short)
     */
    public short getMode() {
        return this.mode;
    }

    /**
     * Writes the extfloodfill record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_EXTFLOODFILL);
        WMFConstants.writeLittleEndian(out, mode);
        // Color in r-g-b-zero format
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);
        // Position
        WMFConstants.writeLittleEndian(out, y);
        WMFConstants.writeLittleEndian(out, x);
    }

    /**
     * Reads the extfloodfill record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // Size and type already read

        // First, mode
        this.mode = WMFConstants.readLittleEndianShort(in);
        // Then: Color in r-g-b-zero format

        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();

        this.color = new Color(r, g, b);

        // Coordinate
        this.y = WMFConstants.readLittleEndianShort(in);
        this.x = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize() {
        return 8;
    }

    /**
     * Returns the content of the extfloodfill record in human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "ExtFloodFill (" + this.x + "," + this.y + "), rgb: (" + this.color.toString() + "), mode: " + this.mode;
    }
}
