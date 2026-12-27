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
 * SetPolyFillMode.java
 *
 * Created on: 15-Mar-2010 20:13
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set poly fill mode record
 *
 * @author Peter Werno
 */
public class SetPolyFillMode extends ShapeRecord implements Record {
    /** Definitions for the fillMode property */
    public static final short FILLMODE_ALTERNATE = 0x0001;
    public static final short FILLMODE_WINDING = 0x0002;

    /** Properties */
    short fillMode;

    /**
     * Creates a new (blank) instance of SetPolyFillMode. The properties can then
     * be set via the read method or the property setters
     */
    public SetPolyFillMode() {
        this.fillMode = 0;
    }

    /**
     * Creates a new instance of SetPolyFillMode with all properties preset
     *
     * @param fillMode (short) the value of the fillMode property
     */
    public SetPolyFillMode(short fillMode) {
        this.fillMode = fillMode;
    }

    /**
     * Creates a new instance of SetPolyFillMode and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetPolyFillMode(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property fillMode
     *
     * @param fillMode (short) new value of property fillMode
     */
    public void setFillMode(short fillMode) {
        this.fillMode = fillMode;
    }

    /**
     * Getter for property fillMode
     *
     * @return the value of the property fillMode (short)
     */
    public short getFillMode() {
        return this.fillMode;
    }

    /**
     * Writes the content of the SetPolyFillMode record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETPOLYFILLMODE);

        WMFConstants.writeLittleEndian(out, this.fillMode);
        WMFConstants.writeLittleEndian(out, (short)0);
    }

    /**
     * Reads the content of a SetPolyFillMode record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.fillMode = WMFConstants.readLittleEndianShort(in);
        // The reserved word is optional, so it is not read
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
     * Returns the content of the SetPolyFillMode record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetPolyFillMode: " + this.fillMode;
    }
}
