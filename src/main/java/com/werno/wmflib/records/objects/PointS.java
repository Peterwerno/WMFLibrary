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
 * PointS.java
 *
 * Created on: 25-Feb-2010 16:14
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the PointS object type
 *
 * @author Peter Werno
 */
public class PointS implements RecordObject {
    /** The properties */
    short x;
    short y;

    /**
     * Creates a new (blank) instance of PointS.
     */
    public PointS() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Creates a new instance of PointS with the properties preset.
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     */
    public PointS(short x, short y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Creates a new instance of PointS and reads all the properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public PointS(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property x
     *
     * @param x (short) new value of property x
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
     * @param y (short) new value of property y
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
     * Writes the point to a stream
     * 
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, x);
        WMFConstants.writeLittleEndian(out, y);
    }

    /**
     * Reads the point from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.x = WMFConstants.readLittleEndianShort(in);
        this.y = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the point object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 2;
    }
}
