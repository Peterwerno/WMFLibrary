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
 * SetROP2.java
 *
 * Created on: 15-Mar-2010 20:25
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set rop 2 record
 *
 * @author Peter Werno
 */
public class SetROP2 extends ShapeRecord implements Record {
    /** Definitions for the drawMode property */
    public static final short ROP2_BLACK = 0x0001;
    public static final short ROP2_NOTMERGEPEN = 0x0002;
    public static final short ROP2_MASKNOTPEN = 0x0003;
    public static final short ROP2_NOTCOPYPEN = 0x0004;
    public static final short ROP2_MASKPENNOT = 0x0005;
    public static final short ROP2_NOT = 0x0006;
    public static final short ROP2_XORPEN = 0x0007;
    public static final short ROP2_NOTMASKPEN = 0x0008;
    public static final short ROP2_MASKPEN = 0x0009;
    public static final short ROP2_NOTXORPEN = 0x000A;
    public static final short ROP2_NOP = 0x000B;
    public static final short ROP2_MERGENOTPEN = 0x000C;
    public static final short ROP2_COPYPEN = 0x000D;
    public static final short ROP2_MERGEPENNOT = 0x000E;
    public static final short ROP2_MERGEPEN = 0x000F;
    public static final short ROP2_WHITE = 0x0010;

    /** Properties */
    short drawMode;

    /**
     * Creates a new (blank) instance of SetROP2. The properties can then be
     * set via the read method or the property setters.
     */
    public SetROP2() {
        this.drawMode = 0;
    }

    /**
     * Creates a new instance of SetROP2 with all properties preset.
     * 
     * @param drawMode (short) the drawing mode flag
     */
    public SetROP2(short drawMode) {
        this.drawMode = drawMode;
    }

    /**
     * Creates a new instance of SetROP2 and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     */
    public SetROP2(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property drawMode
     *
     * @param drawMode (short) new value of property drawMode
     */
    public void setDrawMode(short drawMode) {
        this.drawMode = drawMode;
    }

    /**
     * Getter for property drawMode
     *
     * @return the value of the property drawMode (short)
     */
    public short getDrawMode() {
        return this.drawMode;
    }

    /**
     * Writes the content of the SetROP2 record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETROP2);

        WMFConstants.writeLittleEndian(out, drawMode);
        WMFConstants.writeLittleEndian(out, (short)0);
    }

    /**
     * Reads the content of a SetROP2 record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.drawMode = WMFConstants.readLittleEndianShort(in);
        // The reserved word is optional, so it is not read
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
     * Returns the content of the SetROP2 record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetROP2: " + this.drawMode;
    }
}
