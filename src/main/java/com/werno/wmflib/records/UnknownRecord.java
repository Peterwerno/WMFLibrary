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
 * UnknownRecord.java
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * Keeps the raw content of a record with an unknown function code, so that it
 * is not lost when a file is read and written again.
 */
public class UnknownRecord extends ShapeRecord implements Record {
    private final short function;
    private byte[] data = new byte[0];

    /**
     * Creates a new instance of UnknownRecord without content
     *
     * @param function (short) the function code
     */
    public UnknownRecord(short function) {
        this.function = function;
    }

    /**
     * Returns the function code
     *
     * @return the function code (short)
     */
    public short getFunction() {
        return this.function;
    }

    /**
     * Returns the content without size and function code
     *
     * @return the content (byte[])
     */
    public byte[] getData() {
        return this.data.clone();
    }

    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, getSize());
        WMFConstants.writeLittleEndian(out, this.function);
        out.write(this.data);
        if((this.data.length % 2) == 1) out.write(0);
    }

    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.data = in.readAllBytes();
    }

    @Override
    public int getSize() {
        return 3 + (this.data.length + 1) / 2;
    }

    @Override
    public String toString() {
        return String.format("UnknownRecord 0x%04X, %d bytes", this.function, this.data.length);
    }
}
