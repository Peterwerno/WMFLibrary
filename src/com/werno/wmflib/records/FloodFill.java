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
 * FloodFill.java
 *
 * Created on: 24-Feb-2010 21:26
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class runs a flood fill starting at a given point.
 *
 * @author Peter Werno
 */
public class FloodFill extends ShapeRecord implements Record {
    /** Properties */
    short x;
    short y;
    Color color;

    /**
     * Creates a new (blank) instance of FloodFill. The properties can then be
     * set via the read method or the property setters.
     */
    public FloodFill() {
        this.x = 0;
        this.y = 0;
        this.color = Color.WHITE;
    }

    /**
     * Creates a new instance of FloodFill with all properties preset.
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     * @param color (Color) the fill color
     */
    public FloodFill(short x, short y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    /**
     * Creates a new instance of FloodFill and reads all properties from
     * a stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public FloodFill(InputStream in) throws IOException {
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
     * Writes the content of the floodfill record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_FLOODFILL);
        // Color in r-g-b-zero
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);

        WMFConstants.writeLittleEndian(out, y);
        WMFConstants.writeLittleEndian(out, x);
    }

    /**
     * Reads the floodfill record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // size and type already read

        // Read color in r-g-b-zero mode
        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();
        this.color = new Color(r, g, b);

        // The start coordinates
        this.y = WMFConstants.readLittleEndianShort(in);
        this.x = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize() {
        return 7;
    }

    /**
     * Returns the content of the floodfill record in human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "FloodFill (" + this.x + "," + this.y + ") Color: (" + this.color.toString() + ")";
    }
}
