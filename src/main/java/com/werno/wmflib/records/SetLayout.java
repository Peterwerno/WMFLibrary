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
 * SetLayout.java
 *
 * Created on: 14-Mar-2010 23:33
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the set layout record
 *
 * @author Peter Werno
 */
public class SetLayout extends ShapeRecord implements Record {
    /** Definitions for the layout property */
    public static final short LAYOUT_LTR = 0x0000;
    public static final short LAYOUT_RTL = 0x0001;
    public static final short LAYOUT_BITMAPORIENTATIONPRESERVED = 0x0008;

    /** Properties */
    short layout;

    /**
     * Creates a new (blank) instance of SetLayout. The properties can then be
     * set via the read method or the property setters.
     */
    public SetLayout() {
        this.layout = 0;
    }

    /**
     * Creates a new instance of SetLayout with the propertis preset
     *
     * @param layout (short) the layout
     */
    public SetLayout(short layout) {
        this.layout = layout;
    }

    /**
     * Creates a new instance of SetLayout and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetLayout(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property layout
     *
     * @param layout (short) new value of the property layout
     */
    public void setLayout(short layout) {
        this.layout = layout;
    }

    /**
     * Getter for property layout
     *
     * @return the value of the property layout (short)
     */
    public short getLayout() {
        return this.layout;
    }

    /**
     * Writes the setlayout record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETLAYOUT);
        WMFConstants.writeLittleEndian(out, layout);
        WMFConstants.writeLittleEndian(out, (short)0);
    }

    /**
     * Reads the setlayout record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.layout = WMFConstants.readLittleEndianShort(in);
        in.read();
        in.read();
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
     * Returns the content of the setbkmode record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetLayout (" + this.layout + ")";
    }
}
