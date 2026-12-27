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
 * CIEXYZTriple.java
 *
 * Created on: 09-Mar-2010 19:03
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the CIEXYZTriple object
 *
 * @author Peter Werno
 */
public class CIEXYZTriple implements RecordObject {
    /** Properties */
    CIEXYZ ciexyzRed;
    CIEXYZ ciexyzGreen;
    CIEXYZ ciexyzBlue;

    /**
     * Creates a new (blank) instance of CIEXYZTriple. The properties can then
     * be set using the read method or the property setters
     */
    public CIEXYZTriple() {
        this.ciexyzRed = null;
        this.ciexyzGreen = null;
        this.ciexyzBlue = null;
    }

    /**
     * Creates a new instance of CIEXYZTriple with all properties preset
     *
     * @param ciexyzRed (CIEXYZ) the red instance
     * @param ciexyzGreen (CIEXYZ) the green instance
     * @param ciexyzBlue (CIEXYZ) the blue instance
     */
    public CIEXYZTriple(CIEXYZ ciexyzRed, CIEXYZ ciexyzGreen, CIEXYZ ciexyzBlue) {
        this.ciexyzRed = ciexyzRed;
        this.ciexyzGreen = ciexyzGreen;
        this.ciexyzBlue = ciexyzBlue;
    }

    /**
     * Creates a new instance of CIEXYZTriple and reads all properties from
     * a stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CIEXYZTriple(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property ciexyzRed
     *
     * @param ciexyzRed (CIEXYZ) new value of property ciexyzRed
     */
    public void setCiexyzRed(CIEXYZ ciexyzRed) {
        this.ciexyzRed = ciexyzRed;
    }

    /**
     * Getter for property ciexyzRed
     *
     * @return the value of the property ciexyzRed (CIEXYZ)
     */
    public CIEXYZ getCiexyzRed() {
        return this.ciexyzRed;
    }

    /**
     * Setter for property ciexyzGreen
     *
     * @param ciexyzGreen (CIEXYZ) new value of property ciexyzGreen
     */
    public void setCiexyzGreen(CIEXYZ ciexyzGreen) {
        this.ciexyzGreen = ciexyzGreen;
    }

    /**
     * Getter for property ciexyzGreen
     *
     * @return the value of the property ciexyzGreen (CIEXYZ)
     */
    public CIEXYZ getCiexyzGreen() {
        return this.ciexyzGreen;
    }

    /**
     * Setter for property ciexyzBlue
     *
     * @param ciexyzBlue (CIEXYZ) new value of property ciexyzBlue
     */
    public void setCiexyzBlue(CIEXYZ ciexyzBlue) {
        this.ciexyzBlue = ciexyzBlue;
    }

    /**
     * Getter for property ciexyzBlue
     *
     * @return the value of the property ciexyzBlue (CIEXYZ)
     */
    public CIEXYZ getCiexyzBlue() {
        return this.ciexyzBlue;
    }

    /**
     * Writes the content of the CIEXYZTriple object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        this.ciexyzRed.write(out);
        this.ciexyzGreen.write(out);
        this.ciexyzBlue.write(out);
    }

    /**
     * Reads the content of a CIEXYZTriple object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.ciexyzRed = new CIEXYZ(in);
        this.ciexyzGreen = new CIEXYZ(in);
        this.ciexyzBlue = new CIEXYZ(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return this.ciexyzRed.getSize() + this.ciexyzGreen.getSize() + this.ciexyzBlue.getSize();
    }
}
