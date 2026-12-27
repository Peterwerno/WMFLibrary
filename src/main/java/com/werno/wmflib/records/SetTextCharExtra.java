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
 * SetTextCharExtra.java
 *
 * Created on: 15-Mar-2010 20:38
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set text char extra record
 *
 * @author Peter Werno
 */
public class SetTextCharExtra extends ShapeRecord implements Record {
    /** Properties */
    short charExtra;

    /**
     * Creates a new (blank) instance of SetTextCharExtra. The properties can
     * then be set via the read method or the property setters.
     */
    public SetTextCharExtra() {
        this.charExtra = 0;
    }

    /**
     * Creates a new instance of SetTextCharExtra with all properties preset.
     *
     * @param charExtra (short) the charExtra extra space value
     */
    public SetTextCharExtra(short charExtra) {
        this.charExtra = charExtra;
    }

    /**
     * Creates a new instance of SetTextCharExtra and reads all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetTextCharExtra(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property charExtra
     *
     * @param charExtra (short) new value of property charExtra
     */
    public void setCharExtra(short charExtra) {
        this.charExtra = charExtra;
    }

    /**
     * Getter for property charExtra
     *
     * @return the value of the property charExtra (short)
     */
    public short getCharExtra() {
        return this.charExtra;
    }

    /**
     * Writes the content of the SetTextCharExtra record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETTEXTCHAREXTRA);

        WMFConstants.writeLittleEndian(out, charExtra);
    }

    /**
     * Reads the content of a SetTextCharExtra record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.charExtra = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the SetTextCharExtra record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetTextCharExtra: " + this.charExtra;
    }
}
