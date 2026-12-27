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
 * FillRegion.java
 *
 * Created on: 24-Feb-2010 21:24
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class fills a region with the selected brush
 *
 * @author Peter Werno
 */
public class FillRegion extends ShapeRecord implements Record {
    /** The Properties */
    short region;
    short brush;

    /**
     * Creates a new (blank) instance of FillRegion. The properties can then
     * be filled using either the read method or the property setters
     */
    public FillRegion() {
        this.region = 0;
        this.brush = 0;
    }

    /**
     * Creates a new instance of FillRegion with all properties preset
     *
     * @param region (short) the region id
     * @param brush (short) the brush id
     */
    public FillRegion(short region, short brush) {
        this.region = region;
        this.brush = brush;
    }

    /**
     * Creates a new instance of FillRegion and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public FillRegion(InputStream in) throws IOException {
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
     * Setter for the property brush
     *
     * @param brush (short) new value of the property brush
     */
    public void setBrush(short brush) {
        this.brush = brush;
    }

    /**
     * Getter for the property brush
     *
     * @return the value of the property brush (short)
     */
    public short getBrush() {
        return this.brush;
    }

    /**
     * Writes the content of the fillregion record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_FILLREGION);
        WMFConstants.writeLittleEndian(out, region);
        WMFConstants.writeLittleEndian(out, brush);
    }

    /**
     * Reads the fillregion record from a stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type already read
        this.region = WMFConstants.readLittleEndianShort(in);
        this.brush = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returs the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 5;
    }

    /**
     * Returns the content of the fillregion record in human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "FillRegion region: " + region + ", brush: " + brush;
    }
}
