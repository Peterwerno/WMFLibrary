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
 * SetViewportExt.java
 *
 * Created on: 15-Mar-2010 20:52
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set viewport ext record
 *
 * @author Peter Werno
 */
public class SetViewportExt extends ShapeRecord implements Record {
    /** Properties */
    short x;
    short y;

    /**
     * Creates a new (blank) instance of SetViewportExt. The properties can then
     * be set via the read method or the property setters.
     */
    public SetViewportExt() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Creates a new instance of SetViewportExt with all properties preset.
     *
     * @param x (short)
     * @param y (short)
     */
    public SetViewportExt(short x, short y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Creates a new instance of SetViewPortExt and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetViewportExt(InputStream in) throws IOException {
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
     * Writes the content of the SetViewportExt record to a stream
     * 
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETVIEWPORTEXT);

        WMFConstants.writeLittleEndian(out, y);
        WMFConstants.writeLittleEndian(out, x);
    }

    /**
     * Reads the content of a SetViewportExt record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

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
     * Returns the content of the SetViewportExt record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetViewportExt: (" + this.x + "," + this.y + ")";
    }
}
