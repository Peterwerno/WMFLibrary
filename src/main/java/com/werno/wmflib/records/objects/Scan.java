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
 * Scan.java
 *
 * Created on: 08-Mar-2010 22:34
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Scan record object structure
 *
 * @author Peter Werno
 */
public class Scan implements RecordObject {
    /** Properties */
    short top;
    short bottom;
    short[] scanLeft;
    short[] scanRight;

    /**
     * Creates a new (blank) instance of Scan. The properties can subsequently
     * be set via the read method or the property setters
     */
    public Scan() {
        this.top = 0;
        this.bottom = 0;
        this.scanLeft = null;
        this.scanRight = null;
    }

    /**
     * Creates a new instance of Scan with all properties preset
     * 
     * @param top (short) the top scanline
     * @param bottom (short) the bottom scanline
     * @param scanLeft (short[]) the array of left coordinates
     * @param scanRight (short[]) the array of right coordinates
     */
    public Scan(short top, short bottom, short[] scanLeft, short[] scanRight) {
        this.top = top;
        this.bottom = bottom;
        this.scanLeft = scanLeft;
        this.scanRight = scanRight;
    }

    /**
     * Creates a new instance of Scan and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Scan(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property top
     *
     * @param top (short) new value of the property top
     */
    public void setTop(short top) {
        this.top = top;
    }

    /**
     * Getter for property top
     *
     * @return the value of the property top (short)
     */
    public short getTop() {
        return this.top;
    }

    /**
     * Setter for property bottom
     *
     * @param bottom (short) new value of the property bottom
     */
    public void setBottom(short bottom) {
        this.bottom = bottom;
    }

    /**
     * Getter for property bottom
     *
     * @return the value of the property bottom (short)
     */
    public short getBottom() {
        return this.bottom;
    }

    /**
     * Setter for property scanLeft
     *
     * @param scanLeft (short[]) new value of the property scanLeft
     */
    public void setScanLeft(short[] scanLeft) {
        this.scanLeft = scanLeft;
    }

    /**
     * Getter for property scanLeft
     *
     * @return the value of the property scanLeft (short[])
     */
    public short[] getScanLeft() {
        return this.scanLeft;
    }

    /**
     * Setter for property scanRight
     *
     * @param scanRight (short[]) new value of the property scanRight
     */
    public void setScanRight(short[] scanRight) {
        this.scanRight = scanRight;
    }

    /**
     * Getter for property scanRight
     *
     * @return the value of the property scanRight (short[])
     */
    public short[] getScanRight() {
        return this.scanRight;
    }

    /**
     * Writes the content of the region to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        short count = (short)(scanLeft.length * 2);

        WMFConstants.writeLittleEndian(out, count);
        WMFConstants.writeLittleEndian(out, this.top);
        WMFConstants.writeLittleEndian(out, this.bottom);

        for(int i=0; i<scanLeft.length; i++) {
            WMFConstants.writeLittleEndian(out, this.scanLeft[i]);
            WMFConstants.writeLittleEndian(out, this.scanRight[i]);
        }

        WMFConstants.writeLittleEndian(out, count);
    }

    /**
     * This method reads the scan object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // The count is the number of coordinates, so two per left/right pair
        int count = WMFConstants.readLittleEndianUnsignedShort(in) / 2;
        this.top = WMFConstants.readLittleEndianShort(in);
        this.bottom = WMFConstants.readLittleEndianShort(in);

        this.scanLeft = new short[count];
        this.scanRight = new short[count];

        for(int i=0; i<count; i++) {
            this.scanLeft[i] = WMFConstants.readLittleEndianShort(in);
            this.scanRight[i] = WMFConstants.readLittleEndianShort(in);
        }

        // Overread second instance of count
        WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 4 + scanLeft.length * 2;
    }
}
