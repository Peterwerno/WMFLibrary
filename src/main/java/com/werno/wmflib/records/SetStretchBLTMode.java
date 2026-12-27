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
 * SetStretchBLTMode.java
 *
 * Created on: 15-Mar-2010 20:33
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set stretch blt mode record
 *
 * @author Peter Werno
 */
public class SetStretchBLTMode extends ShapeRecord implements Record {
    /** Definitions for the stretchMode property */
    public static final short STRETCHMODE_BLACKONWHITE = 0x0001;
    public static final short STRETCHMODE_WHITEONBLACK = 0x0002;
    public static final short STRETCHMODE_COLORONCOLOR = 0x0003;
    public static final short STRETCHMODE_HALFTONE = 0x0004;
    
    /** Properties */
    short stretchMode;

    /**
     * Creates a new (blank) instance of SetStretchBLTMode. The properties can then be
     * set via the read method or the property setters.
     */
    public SetStretchBLTMode() {
        this.stretchMode = 0;
    }

    /**
     * Creates a new instance of SetStretchBLTMode with all properties preset.
     *
     * @param drawMode (short) the drawing mode flag
     */
    public SetStretchBLTMode(short stretchMode) {
        this.stretchMode = stretchMode;
    }

    /**
     * Creates a new instance of SetStretchBLTMode and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     */
    public SetStretchBLTMode(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property stretchMode
     *
     * @param stretchMode (short) new value of property stretchMode
     */
    public void setStretchMode(short stretchMode) {
        this.stretchMode = stretchMode;
    }

    /**
     * Getter for property stretchMode
     *
     * @return the value of the property stretchMode (short)
     */
    public short getStretchMode() {
        return this.stretchMode;
    }

    /**
     * Writes the content of the SetStretchBLTMode record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETSTRETCHBLTMODE);

        WMFConstants.writeLittleEndian(out, stretchMode);
        WMFConstants.writeLittleEndian(out, (short)0);
    }

    /**
     * Reads the content of a SetStretchBLTMode record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.stretchMode = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the SetStretchBLTMode record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetStretchBLTMode: " + this.stretchMode;
    }
}
