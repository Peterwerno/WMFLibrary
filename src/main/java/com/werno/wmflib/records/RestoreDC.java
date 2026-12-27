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
 * RestoreDC.java
 *
 * Created on: 14-Mar-2010 23:05
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Restore DC record
 *
 * @author Peter Werno
 */
public class RestoreDC extends ShapeRecord implements Record {
    /** Properties */
    short nSavedDC;

    /**
     * Creates a new (blank) instance of RestoreDC. The properties can then be
     * set via the read method or the property setters.
     */
    public RestoreDC() {
        this.nSavedDC = 0;
    }

    /**
     * Creates a new instance of RestoreDC with all properties preset.
     *
     * @param nSavedDC (short) the reference to a saved state
     */
    public RestoreDC(short nSavedDC) {
        this.nSavedDC = nSavedDC;
    }

    /**
     * Creates a new instance of RestoreDC and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public RestoreDC(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property nSavedDC
     *
     * @param nSavedDC (short) new value of property nSavedDC
     */
    public void setNSavedDC(short nSavedDC) {
        this.nSavedDC = nSavedDC;
    }

    /**
     * Getter for property nSavedDC
     *
     * @return the value of the property nSavedDC (short)
     */
    public short getNSavedDC() {
        return this.nSavedDC;
    }

    /**
     * Writes the content of the restore dc record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_RESTOREDC);

        WMFConstants.writeLittleEndian(out, nSavedDC);
    }

    /**
     * Reads the content of a restore dc record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.nSavedDC = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 4;
    }

    /**
     * Returns the content of the RestoreDC record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "RestoreDC: " + this.nSavedDC;
    }
}
