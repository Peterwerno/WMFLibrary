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
 * Contact the Author at pwerno at gmx dot de
 * Peter Werno
 *
 * SetTextAlign.java
 *
 * Created on: 25-Feb-2010 20:57
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * change the text alignment
 *
 * @author Peter Werno
 */
public class SetTextAlign extends ShapeRecord implements Record {
    /** Definitions for the alignmentMode property */
    public static final short ALIGNMENT_LEFT = 0x0000;
    public static final short ALIGNMENT_RIGHT = 0x0002;
    public static final short ALIGNMENT_CENTER = 0x0006;
    /** Vertical alignment, can be combined with one of the others */
    public static final short ALIGNMENT_BASELINE = 0x0018;

    /** Properties */
    short alignmentMode;

    /**
     * Creates a new (blank) instance of SetTextAlign. The properties can then
     * be set via the read method or the property setters.
     */
    public SetTextAlign() {
        this.alignmentMode = ALIGNMENT_LEFT;
    }

    /**
     * Creates a new instance of SetTextAlign with all properties preset.
     *
     * @param alignmentMode (short) the alignment mode (see definitions above)
     */
    public SetTextAlign(short alignmentMode) {
        this.alignmentMode = alignmentMode;
    }

    /**
     * Creates a new instance of SetTextAlign and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetTextAlign(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property alignmentMode
     *
     * @param alignmentMode (short) new value of property alignmentMode
     */
    public void setAlignmentMode(short alignmentMode) {
        this.alignmentMode = alignmentMode;
    }

    /**
     * Getter for property alignmentMode
     *
     * @return the value of the property alignmentMode (short)
     */
    public short getAlignmentMode() {
        return this.alignmentMode;
    }

    /**
     * Writes the content of the SetTextAlign record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETTEXTALIGN);
        WMFConstants.writeLittleEndian(out, alignmentMode);
        out.write(0);
        out.write(0);
    }

    /**
     * Reads the content of a set text align record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.alignmentMode = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetTextAlign alignmentMode: " + this.alignmentMode;
    }
}
