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
 * SetMapperFlags.java
 *
 * Created on: 15-Mar-2010 19:55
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
public class SetMapperFlags extends ShapeRecord implements Record {
    /** Properties */
    int mapperValues;

    /**
     * Creates a new (blank) instance of SetMapperFlags. The properties can then
     * be set via the read method or the property setters
     */
    public SetMapperFlags() {
        this.mapperValues = 0;
    }

    /**
     * Creates a new instance of SetMapperFlags with all properties preset
     *
     * @param mapMode (short) the value of the mapMode property
     */
    public SetMapperFlags(int mapperValues) {
        this.mapperValues = mapperValues;
    }

    /**
     * Creates a new instance of SetMapperFlags and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetMapperFlags(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property mapperValues
     *
     * @param mapperValues (short) new value of property mapperValues
     */
    public void setMapperValues(int mapperValues) {
        this.mapperValues = mapperValues;
    }

    /**
     * Getter for property mapperValues
     *
     * @return the value of the property mapperValues (short)
     */
    public int getMapperValues() {
        return this.mapperValues;
    }

    /**
     * Writes the content of the SetMapperFlags record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETMAPPERFLAGS);

        WMFConstants.writeLittleEndian(out, this.mapperValues);
    }

    /**
     * Reads the content of a SetMapperFlags record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.mapperValues = WMFConstants.readLittleEndianInt(in);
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
     * Returns the content of the SetMapperFlags record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetMapperFlags: " + this.mapperValues;
    }
}
