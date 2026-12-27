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
 * SizeL.java
 *
 * Created on: 09-Mar-2010 18:40
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the SizeL record object structure
 *
 * @author Peter Werno
 */
public class SizeL implements RecordObject {
    /** Properties */
    int cx;
    int cy;

    /**
     * Creates a new (blank) instance of SizeL. The properties can subsequently
     * be set via the read method or the property setters
     */
    public SizeL() {
        this.cx = 0;
        this.cy = 0;
    }

    /**
     * Creates a new instance of SizeL with all properties preset
     *
     * @param cx (int) the x coordinate
     * @param cy (int) the y coordinate
     */
    public SizeL(int cx, int cy) {
        this.cx = cx;
        this.cy = cy;
    }

    /**
     * Setter for property cx
     *
     * @param cx (int) new value of the property cx
     */
    public void setCx(int cx) {
        this.cx = cx;
    }

    /**
     * Getter for property cx
     *
     * @return the value of the property cx (int)
     */
    public int getCx() {
        return this.cx;
    }

    /**
     * Setter for property cy
     *
     * @param cy (int) new value of the property cy
     */
    public void setCy(int cy) {
        this.cy = cy;
    }

    /**
     * Getter for property cy
     *
     * @return the value of the property cy (int)
     */
    public int getCy() {
        return this.cy;
    }

    /**
     * Writes the SizeL object to a stream
     * 
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, this.cx);
        WMFConstants.writeLittleEndian(out, this.cy);
    }

    /**
     * Reads the SizeL object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.cx = WMFConstants.readLittleEndianInt(in);
        this.cy = WMFConstants.readLittleEndianInt(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 4;
    }
}
