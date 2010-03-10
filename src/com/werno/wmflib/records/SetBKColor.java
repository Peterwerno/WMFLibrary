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
 * SetBKColor.java
 *
 * Created on: 25-Feb-2010 20:27
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the setbkcolor record
 *
 * @author Peter Werno
 */
public class SetBKColor extends ShapeRecord implements Record {
    /** Properties */
    Color color;

    /**
     * Creates a new (blank) instance of SetBKColor. The properties can then be
     * set via the read method or the property setters.
     */
    public SetBKColor() {
        this.color = Color.WHITE;
    }

    /**
     * Creates a new instance of SetBKColor with the properties preset
     *
     * @param color (Color) the color
     */
    public SetBKColor(Color color) {
        this.color = color;
    }

    /**
     * Creates a new instance of SetBKColor and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetBKColor(InputStream in) throws IOException {
        this.read(in);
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
     * Writes the setbkcolor record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETBKCOLOR);
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);
    }

    /**
     * Reads teh setbkcolor record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();

        this.color = new Color(r, g, b);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize() {
        return 5;
    }

    /**
     * Returns the content of the setbkcolor record in a human readable format
     *
     * @return the content (String)
     */
    public String toString() {
        return "SetBKColor (" + this.color.toString() + ")";
    }
}
