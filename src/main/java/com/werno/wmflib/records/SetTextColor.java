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
 * SetTextColor.java
 *
 * Created on: 25-Feb-2010 21:05
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class is used to change the color of text
 *
 * @author Peter Werno
 */
public class SetTextColor extends ShapeRecord implements Record {
    /** Properties */
    Color color;

    /**
     * Creats a new (blank) instance of SetTextColor. The properties can then
     * be set via the read method or the property setters.
     */
    public SetTextColor() {
        this.color = Color.BLACK;
    }

    /**
     * Creates a new instance of SetTextColor with all properties preset
     *
     * @param color (Color) the text color
     */
    public SetTextColor(Color color) {
        this.color = color;
    }

    /**
     * Creates a new instance of SetTextColor and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetTextColor(InputStream in) throws IOException {
        this.read(in);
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
     * Writes the content of the record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETTEXTCOLOR);
        out.write(this.color.getRed());
        out.write(this.color.getGreen());
        out.write(this.color.getBlue());
        out.write(0);
    }

    /**
     * Reads the content of a settextcolor record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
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
    @Override
    public int getSize() {
        return 5;
    }

    /**
     * Returns the content of the record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetTextColor (" + this.color.toString() + ")";
    }
}
