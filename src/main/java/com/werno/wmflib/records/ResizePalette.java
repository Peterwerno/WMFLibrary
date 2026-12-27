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
 * ResizePalette.java
 *
 * Created on: 14-Mar-2010 22:54
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the resize palette record
 *
 * @author Peter Werno
 */
public class ResizePalette extends ShapeRecord implements Record {
    /** Properties */
    short numberOfEntries;

    /**
     * Creates a new (blank) instance of ResizePalette. The properties can then
     * be set via the read method or the property setters.
     */
    public ResizePalette() {
        this.numberOfEntries = 0;
    }

    /**
     * Creates a new instance of ResizePalette with all properties preset.
     *
     * @param numberOfEntries (short) the new number of palette entries
     */
    public ResizePalette(short numberOfEntries) {
        this.numberOfEntries = numberOfEntries;
    }

    /**
     * Creates a new instance of ResizePalette and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public ResizePalette(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property numberOfEntries
     *
     * @param numberOfEntries (short) new value of property numberOfEntries
     */
    public void setNumberOfEntries(short numberOfEntries) {
        this.numberOfEntries = numberOfEntries;
    }

    /**
     * Getter for property numberOfEntries
     *
     * @return the value of the property numberOfEntries (short)
     */
    public short getNumberOfEntries() {
        return this.numberOfEntries;
    }

    /**
     * Writes the content of the ResizePalette object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_RESIZEPALETTE);

        WMFConstants.writeLittleEndian(out, numberOfEntries);
    }

    /**
     * Reads the content of a ResizePalette object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type habe already been read

        this.numberOfEntries = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the ResizePalette record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "ResizePalette: " + this.numberOfEntries;
    }
}
