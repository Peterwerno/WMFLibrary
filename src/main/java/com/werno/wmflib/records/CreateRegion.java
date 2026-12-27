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
 * CreateRegion.java
 *
 * Created on: 23-Feb-2010 11:21
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.Region;

/**
 * This class implements the create region record
 *
 * @author Peter Werno
 */
public class CreateRegion extends ObjectRecord implements Record {
    /** Properties */
    Region region;

    /**
     * Creates a new (blank) instance of CreateRegion. The properties can then
     * be set via the read method or the property setters
     */
    public CreateRegion() {
        this.region = null;
    }

    /**
     * Creates a new instance of CreateRegion with all properties preset
     *
     * @param region (Region) the region
     */
    public CreateRegion(Region region) {
        this.region = region;
    }

    /**
     * Creates a new instance of CreateRegion and reads all properties from a
     * stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CreateRegion(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for the property region
     *
     * @param region (Region) new value of the property region
     */
    public void setRegion(Region region) {
        this.region = region;
    }

    /**
     * Getter for the property region
     *
     * @return the value of the property region (Region)
     */
    public Region getRegion() {
        return this.region;
    }

    /**
     * Writes the CreateRegion record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEREGION);
        this.region.write(out);
    }

    /**
     * Reads the CreateRegion record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Assume that size and type have already been read
        this.region = new Region();
        this.region.read(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 3 + this.region.getSize();
    }

    /**
     * Returns the content of the CreateRegion record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "CreateRegion: " + this.region.toString();
    }
}
