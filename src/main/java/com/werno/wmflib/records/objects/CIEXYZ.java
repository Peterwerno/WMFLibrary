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
 * CIEXYZ.java
 *
 * Created on: 09-Mar-2010 18:54
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the CIEXYZ object
 *
 * @author Peter Werno
 */
public class CIEXYZ implements RecordObject {
    /** Properties */
    int ciexyzX;
    int ciexyzY;
    int ciexyzZ;

    /**
     * Creates a new (blank) instance of CIEXYZ. The properties can then be set
     * via the read method or the property setters.
     */
    public CIEXYZ() {
        this.ciexyzX = 0;
        this.ciexyzY = 0;
        this.ciexyzZ = 0;
    }

    /**
     * Creates a new instance of CIEXYZ with all properties preset.
     *
     * @param ciexyzX (int) the x coordinate
     * @param ciexyzY (int) the y coordinate
     * @param ciexyzZ (int) the z coordinate
     */
    public CIEXYZ(int ciexyzX, int ciexyzY, int ciexyzZ) {
        this.ciexyzX = ciexyzX;
        this.ciexyzY = ciexyzY;
        this.ciexyzZ = ciexyzZ;
    }

    /**
     * Creates a new instance of CIEXYZ and reads in all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CIEXYZ(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property ciexyzX
     *
     * @param ciexyzX (int) new value of the property ciexyzX
     */
    public void setCiexyzX(int ciexyzX) {
        this.ciexyzX = ciexyzX;
    }

    /**
     * Getter for property ciexyzX
     *
     * @return the value of the property ciexyzX (int)
     */
    public int getCiexyzX() {
        return this.ciexyzX;
    }

    /**
     * Setter for property ciexyzY
     *
     * @param ciexyzY (int) new value of the property ciexyzY
     */
    public void setCiexyzY(int ciexyzY) {
        this.ciexyzY = ciexyzY;
    }

    /**
     * Getter for property ciexyzY
     *
     * @return the value of the property ciexyzY (int)
     */
    public int getCiexyzY() {
        return this.ciexyzY;
    }

    /**
     * Setter for property ciexyzZ
     *
     * @param ciexyzZ (int) new value of the property ciexyzZ
     */
    public void setCiexyzZ(int ciexyzZ) {
        this.ciexyzZ = ciexyzZ;
    }

    /**
     * Getter for property ciexyzZ
     *
     * @return the value of the property ciexyzZ (int)
     */
    public int getCiexyzZ() {
        return this.ciexyzZ;
    }

    /**
     * Writes the CIEXYZ object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, this.ciexyzX);
        WMFConstants.writeLittleEndian(out, this.ciexyzY);
        WMFConstants.writeLittleEndian(out, this.ciexyzZ);
    }

    /**
     * Reads the CIEXYZ object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.ciexyzX = WMFConstants.readLittleEndianInt(in);
        this.ciexyzY = WMFConstants.readLittleEndianInt(in);
        this.ciexyzZ = WMFConstants.readLittleEndianInt(in);
    }

    /**
     * Returns the size (in words) of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 6;
    }
}
