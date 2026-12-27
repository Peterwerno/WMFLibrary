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
 * FrameRegion.java
 *
 * Created on: 24-Feb-2010 21:33
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the frame region record
 *
 * @author Peter Werno
 */
public class FrameRegion extends ShapeRecord implements Record {
    /** The properties */
    short region;
    short brush;
    short width;
    short height;

    /**
     * Creates a new (blank) instance of FrameRegion. The properties can then be
     * filled via the read-method or via the property setters.
     */
    public FrameRegion() {
        this.region = 0;
        this.brush = 0;
        this.width = 0;
        this.height = 0;
    }

    /**
     * Creates a new instance of FrameRegion with all properties preset.
     *
     * @param region (short) the region id
     * @param brush (short) the brush id
     * @param width (short) the width
     * @param height (short) the height
     */
    public FrameRegion(short region, short brush, short width, short height) {
        this.region = region;
        this.brush = brush;
        this.width = width;
        this.height = height;
    }

    /**
     * Creates a new instance of FrameRegion and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public FrameRegion(InputStream in) throws IOException {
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
     * Setter for the property width
     *
     * @param width (short) new value of the property width
     */
    public void setWidth(short width) {
        this.width = width;
    }

    /**
     * Getter for the property width
     *
     * @return the value of the property width (short)
     */
    public short getWidth() {
        return this.width;
    }

    /**
     * Setter for the property height
     *
     * @param height (short) new value of the property height
     */
    public void setHeight(short height) {
        this.height = height;
    }

    /**
     * Getter for the property height
     *
     * @return the value of the property height (short)
     */
    public short getHeight() {
        return this.height;
    }

    /**
     * Writes the frameregion record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_FRAMEREGION);
        WMFConstants.writeLittleEndian(out, region);
        WMFConstants.writeLittleEndian(out, brush);
        WMFConstants.writeLittleEndian(out, height);
        WMFConstants.writeLittleEndian(out, width);
    }

    /**
     * Reads the frameregion record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type already read
        this.region = WMFConstants.readLittleEndianShort(in);
        this.brush = WMFConstants.readLittleEndianShort(in);
        this.height = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 7;
    }

    /**
     * Returns the content of the frameregion record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "FrameRegion Region: " + this.region + ", brush: " + this.brush + ", width: " + this.width + ", height: " + this.height;
    }
}
