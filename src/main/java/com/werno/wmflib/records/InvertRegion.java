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
 * InvertRegion.java
 *
 * Created on: 24-Feb-2010 21:36
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the invert region record
 *
 * @author Peter Werno
 */
public class InvertRegion extends ShapeRecord implements Record {
    /** Properties */
    short region;

    /**
     * Creates a new (blank) instance of InvertRegion. The properties can then
     * be set via the read method or via the property setters
     */
    public InvertRegion() {
        this.region = 0;
    }

    /**
     * Creates a new instance of InvertRegion with all properties preset.
     *
     * @param region (short) the region id
     */
    public InvertRegion(short region) {
        this.region = region;
    }

    /**
     * Creates a new instance of InvertRegion and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public InvertRegion(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for the property region
     *
     * @param region (short) new value of the property region
     */
    public void setRegion(short region) {
        this.region = region;
    }

    /**
     * Getter for the property region
     *
     * @return the value of the property region (short)
     */
    public short getRegion() {
        return this.region;
    }

    /**
     * Writes the invertregion record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_INVERTREGION);
        WMFConstants.writeLittleEndian(out, region);
    }

    /**
     * Reads the invertregion record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type already read
        this.region = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the invertregion record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "InvertRegion region: " + this.region;
    }
}
