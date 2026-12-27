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
 * SetBKMode.java
 *
 * Created on: 25-Feb-2010 20:36
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the setbkmode record
 *
 * @author Peter Werno
 */
public class SetBKMode extends ShapeRecord implements Record {
    /** Definitions for the bkMode property */
    public static final short BKMODE_TRANSPARENT = 0x0001;
    public static final short BKMODE_OPAQUE = 0x0002;

    /** Properties */
    short bkMode;

    /**
     * Creates a new (blank) instance of ShapeRecord. The properties can then be
     * set via the read method or the property setters.
     */
    public SetBKMode() {
        this.bkMode = 0;
    }

    /**
     * Creates a new instance of SetBKMode with the propertis preset
     *
     * @param bkMode (short) the bkMode
     */
    public SetBKMode(short bkMode) {
        this.bkMode = bkMode;
    }

    /**
     * Creates a new instance of SetBKMode and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetBKMode(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property bkMode
     *
     * @param bkMode (short) new value of the property bkMode
     */
    public void setBKMode(short bkMode) {
        this.bkMode = bkMode;
    }

    /**
     * Getter for property bkMode
     *
     * @return the value of the property bkMode (short)
     */
    public short getBKMode() {
        return this.bkMode;
    }

    /**
     * Writes the setbkmode record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETBKMODE);
        WMFConstants.writeLittleEndian(out, bkMode);
        WMFConstants.writeLittleEndian(out, (short)0);
    }

    /**
     * Reads the setbkmode record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.bkMode = WMFConstants.readLittleEndianShort(in);
        in.read();
        in.read();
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
     * Returns the content of the setbkmode record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetBKMode (" + this.bkMode + ")";
    }
}
