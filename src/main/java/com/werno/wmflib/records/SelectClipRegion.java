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
 * SelectClipRegion.java
 *
 * Created on: 23-Feb-2010 11:32
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * Implements the select clip region record
 *
 * @author Peter Werno
 */
public class SelectClipRegion extends ShapeRecord implements Record {
    /** The properties */
    short region;

    /**
     * Creates a new (blank) instance of SelectClipRegion. The properties can
     * then be set by the read-method or the property setters
     */
    public SelectClipRegion() {
        this.region = 0;
    }

    /**
     * Creates a new instance of SelectClipRegion with the properties preset
     *
     * @param region (short) the region id
     */
    public SelectClipRegion(short region) {
        this.region = region;
    }

    /**
     * Creates a new instance of SelectClipRegion and reads all properties
     * from a stream
     *
     * @param in (InputStream)
     * @throws IOException
     */
    public SelectClipRegion(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property region
     *
     * @param region (short) new value of property region
     */
    public void setRegion(short region) {
        this.region = region;
    }

    /**
     * Getter for property region
     *
     * @return the value of the property region (short)
     */
    public short getRegion() {
        return this.region;
    }

    /**
     * Writes the selectclipregion record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SELECTCLIPREGION);
        WMFConstants.writeLittleEndian(out, region);
    }

    /**
     * Reads the selectclipregion record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.region = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return ths size (short)
     */
    @Override
    public int getSize() {
        return 4;
    }

    /**
     * Returns the content of the selectclipregion record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SelectClipRegion: regionid: " + this.region;
    }
}
