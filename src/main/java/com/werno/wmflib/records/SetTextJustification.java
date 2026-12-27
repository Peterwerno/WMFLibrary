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
 * SetTextJustification.java
 *
 * Created on: 15-Mar-2010 20:47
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
public class SetTextJustification extends ShapeRecord implements Record {
    /** Properties */
    short breakCount;
    short breakExtra;

    /**
     * Creates a new (blank) instance of SetTextJustification. The properties can
     * then be set via the read method or the property setters.
     */
    public SetTextJustification() {
        this.breakCount = 0;
        this.breakExtra = 0;
    }

    /**
     * Creates a new instance of SetTextJustification with all properties preset.
     *
     * @param breakCount (short) the breakCount property
     * @param breakExtra (short) the breakExtra property
     */
    public SetTextJustification(short breakCount, short breakExtra) {
        this.breakCount = breakCount;
        this.breakExtra = breakExtra;
    }

    /**
     * Creates a new instance of SetTextJustification and reads all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetTextJustification(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property breakCount
     *
     * @param breakCount (short) new value of property breakCount
     */
    public void setBreakCount(short breakCount) {
        this.breakCount = breakCount;
    }

    /**
     * Getter for property breakCount
     *
     * @return the value of the property breakCount (short)
     */
    public short getBreakCount() {
        return this.breakCount;
    }

    /**
     * Setter for property breakExtra
     *
     * @param breakExtra (short) new value of property breakExtra
     */
    public void setBreakExtra(short breakExtra) {
        this.breakExtra = breakExtra;
    }

    /**
     * Getter for property breakExtra
     *
     * @return the value of the property breakExtra (short)
     */
    public short getBreakExtra() {
        return this.breakExtra;
    }

    /**
     * Writes the content of the SetTextJustification record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETTEXTJUSTIFICATION);

        WMFConstants.writeLittleEndian(out, breakCount);
        WMFConstants.writeLittleEndian(out, breakExtra);
    }

    /**
     * Reads the content of a SetTextJustification record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.breakCount = WMFConstants.readLittleEndianShort(in);
        this.breakExtra = WMFConstants.readLittleEndianShort(in);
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
     * Returns the content of the SetTextJustification record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetTextJustification: " + this.breakCount + "/" + this.breakExtra;
    }
}
