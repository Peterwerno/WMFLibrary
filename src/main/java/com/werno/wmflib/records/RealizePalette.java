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
 * RealizePalette.java
 *
 * Created on: 14-Mar-2010 22:46
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the realize palette record
 *
 * @author Peter Werno
 */
public class RealizePalette extends ShapeRecord implements Record {
    /**
     * Creates a new (blank) instance of RealizePalette
     */
    public RealizePalette() {
        // Do nothing
    }

    /**
     * Creates a new instance of RealizePalette and reads all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     */
    public RealizePalette(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Writes the content of the RealizePalette record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_REALIZEPALETTE);
    }

    /**
     * Reads the content of a RealizePalette record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read,
        // so do nothing here
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 3;
    }

    /**
     * Returns the content of the RealizePalette record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "RealizePalette";
    }
}
