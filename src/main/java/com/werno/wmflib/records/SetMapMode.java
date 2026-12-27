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
 * SetMapMode.java
 *
 * Created on: 15-Mar-2010 19:52
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set map mode record
 *
 * @author Peter Werno
 */
public class SetMapMode extends ShapeRecord implements Record {
    /** Definitions for the mapMode property */
    public static final short MAPMODE_TEXT = 0x0001;
    public static final short MAPMODE_LOMETRIC = 0x0002;
    public static final short MAPMODE_HIMETRIC = 0x0003;
    public static final short MAPMODE_LOENGLISH = 0x0004;
    public static final short MAPMODE_HIENGLISH = 0x0005;
    public static final short MAPMODE_TWIPS = 0x0006;
    public static final short MAPMODE_ISOTROPIC = 0x0007;
    public static final short MAPMODE_ANISOTROPIC = 0x0008;

    /** Properties */
    short mapMode;

    /**
     * Creates a new (blank) instance of SetMapMode. The properties can then
     * be set via the read method or the property setters
     */
    public SetMapMode() {
        this.mapMode = 0;
    }

    /**
     * Creates a new instance of SetMapMode with all properties preset
     *
     * @param mapMode (short) the value of the mapMode property
     */
    public SetMapMode(short mapMode) {
        this.mapMode = mapMode;
    }

    /**
     * Creates a new instance of SetMapMode and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetMapMode(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property mapMode
     *
     * @param mapMode (short) new value of property mapMode
     */
    public void setMapMode(short mapMode) {
        this.mapMode = mapMode;
    }

    /**
     * Getter for property mapMode
     *
     * @return the value of the property mapMode (short)
     */
    public short getMapMode() {
        return this.mapMode;
    }

    /**
     * Writes the content of the SetMapMode record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETMAPMODE);

        WMFConstants.writeLittleEndian(out, mapMode);
    }

    /**
     * Reads the content of a SetMapMode record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.mapMode = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the SetMapMode record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetMapMode: " + this.mapMode;
    }
}
