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
 * BitmapCoreHeader.java
 *
 * Created on: 08-Mar-2010 20:35
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the BitmapCoreHeader object structure
 *
 * @author Peter werno
 */
public class BitmapCoreHeader implements RecordObject {
    /** Definitions for the bitCount property */
    public static final short BITCOUNT_0 = 0x0000;
    public static final short BITCOUNT_1 = 0x0001;
    public static final short BITCOUNT_2 = 0x0004;
    public static final short BITCOUNT_3 = 0x0008;
    public static final short BITCOUNT_4 = 0x0010;
    public static final short BITCOUNT_5 = 0x0018;
    public static final short BITCOUNT_6 = 0x0020;

    /** Properties */
    short width;
    short height;
    short planes;
    short bitCount;

    /**
     * Creates a new (blank) instance of BitmapCoreHeader. The properties can
     * subsequently be set via the read method or the property setters.
     */
    public BitmapCoreHeader() {
        this.width = 0;
        this.height = 0;
        this.planes = 0;
        this.bitCount = 0;
    }

    /**
     * Creates a new instance of BitmapCoreHeader with all properties preset.
     *
     * @param width (short) the width
     * @param height (short) the height
     * @param planes (short) the number of planes
     * @param bitCount (short) the bitCount value
     */
    public BitmapCoreHeader(short width, short height, short planes, short bitCount) {
        this.width = width;
        this.height = height;
        this.planes = planes;
        this.bitCount = bitCount;
    }

    /**
     * Creates a new instance of BitmapCoreHeader and reads in all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public BitmapCoreHeader(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property width
     *
     * @param width (short) new value of property width
     */
    public void setWidth(short width) {
        this.width = width;
    }

    /**
     * Getter for property width
     *
     * @return the value of the property width (short)
     */
    public short getWidth() {
        return this.width;
    }

    /**
     * Setter for property height
     *
     * @param height (short) new value of property height
     */
    public void setHeight(short height) {
        this.height = height;
    }

    /**
     * Getter for property height
     *
     * @return the value of the property height (short)
     */
    public short getHeight() {
        return this.height;
    }

    /**
     * Setter for property planes
     *
     * @param planes (short) new value of property planes
     */
    public void setPlanes(short planes) {
        this.planes = planes;
    }

    /**
     * Getter for property planes
     *
     * @return the value of the property planes (short)
     */
    public short getPlanes() {
        return this.planes;
    }

    /**
     * Setter for property bitCount
     *
     * @param bitCount (short) new value of property bitCount
     */
    public void setBitCount(short bitCount) {
        this.bitCount = bitCount;
    }

    /**
     * Getter for property bitCount
     *
     * @return the value of the property bitCount (short)
     */
    public short getBitCount() {
        return this.bitCount;
    }

    /**
     * Writes the BitmapCoreHeader object to a stream
     *
     * @param out (OutputStream) the stresm
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, width);
        WMFConstants.writeLittleEndian(out, height);
        WMFConstants.writeLittleEndian(out, planes);
        WMFConstants.writeLittleEndian(out, bitCount);
    }

    /**
     * Reads the BitmapCoreHeader object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Assume the size has already been read
        this.width = WMFConstants.readLittleEndianShort(in);
        this.height = WMFConstants.readLittleEndianShort(in);
        this.planes = WMFConstants.readLittleEndianShort(in);
        this.bitCount = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the object, according to the MS Documentation in
     * BYTES
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 12;
    }
}
