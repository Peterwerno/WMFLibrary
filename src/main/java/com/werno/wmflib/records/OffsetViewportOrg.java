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
 * OffsetViewportOrg.java
 *
 * Created on: 14-Mar-2010 22:42
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the offset viewport org record
 *
 * @author Peter Werno
 */
public class OffsetViewportOrg extends ShapeRecord implements Record {
    /** Properties */
    short xOffset;
    short yOffset;

    /**
     * Creates a new (blank) instance of OffsetViewportOrg. The properties can then
     * be set via the read method or the property setters
     */
    public OffsetViewportOrg() {
        this.xOffset = 0;
        this.yOffset = 0;
    }

    /**
     * Creates a new instance of OffsetViewportOrg with all properties preset.
     *
     * @param xOffset (short) the x offset
     * @param yOffset (short) the y offset
     */
    public OffsetViewportOrg(short xOffset, short yOffset) {
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    /**
     * Creates a new instance of OffsetViewportOrg and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public OffsetViewportOrg(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property xOffset
     *
     * @param xOffset (short) new value of property xOffset
     */
    public void setXOffset(short xOffset) {
        this.xOffset = xOffset;
    }

    /**
     * Getter for property xOffset
     *
     * @return the value of the property xOffset (short)
     */
    public short getXOffset() {
        return this.xOffset;
    }

    /**
     * Setter for property yOffset
     *
     * @param yOffset (short) new value of property yOffset
     */
    public void setYOffset(short yOffset) {
        this.yOffset = yOffset;
    }

    /**
     * Getter for property yOffset
     *
     * @return the value of the property yOffset (short)
     */
    public short getYOffset() {
        return this.yOffset;
    }

    /**
     * Writes the content of the OffsetViewportOrg record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_OFFSETVIEWPORTORG);

        WMFConstants.writeLittleEndian(out, this.yOffset);
        WMFConstants.writeLittleEndian(out, this.xOffset);
    }

    /**
     * Reads the content of an OffsetViewportOrg from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have been read

        this.yOffset = WMFConstants.readLittleEndianShort(in);
        this.xOffset = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize(){
        return 5;
    }

    /**
     * Returns the content of the OffsetViewportOrg record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "OffsetViewportOrg: (" + this.xOffset + "/" + this.yOffset + ")";
    }
}
