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
 * LineTo.java
 *
 * Created on: 24-Feb-2010 21:39
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class class implements the line to record
 *
 * @author Peter Werno
 */
public class LineTo extends ShapeRecord implements Record {
    /** The properties */
    short x;
    short y;

    /**
     * Creates a new (blank) instance of LineTo. The properties can then be
     * filled via the read-method or the property setters.
     */
    public LineTo() {
        this.x = 0;
        this.y = 0;
    }

    /*+
     * Creates a new instance of LineTo with the coordinates preset.
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     */
    public LineTo(short x, short y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Creates a new instance of LineTo and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public LineTo(InputStream in) throws IOException {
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
     * Writes the lineto record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_LINETO);
        WMFConstants.writeLittleEndian(out, y);
        WMFConstants.writeLittleEndian(out, x);
    }

    /**
     * Reads the lineto record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type already read
        this.y = WMFConstants.readLittleEndianShort(in);
        this.x = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the lineto record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "LineTo (" + this.x + "," + this.y + ")";
    }
}
