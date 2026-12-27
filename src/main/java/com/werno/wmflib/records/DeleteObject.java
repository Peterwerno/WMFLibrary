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
 * DeleteObject.java
 *
 * Created on: 23-Feb-2010 11:25
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the delete object record
 *
 * @author Peter Werno
 */
public class DeleteObject extends ShapeRecord implements Record {
    /** The properties */
    short objectIndex;

    /**
     * Creates a new (blank) instance of DeleteObject. The properties can then
     * be set via the read method or the property setters
     */
    public DeleteObject() {
        this.objectIndex = 0;
    }

    /**
     * Creates a new instance of DeleteObject with all properties preset
     *
     * @param objectIndex (short) the object id
     */
    public DeleteObject(short objectIndex) {
        this.objectIndex = objectIndex;
    }

    /**
     * Creates a new instance of DeleteObject and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public DeleteObject(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property objectIndex
     *
     * @param objectIndex (short) new value of property objectIndex
     */
    public void setObjectIndex(short objectIndex) {
        this.objectIndex = objectIndex;
    }

    /**
     * Getter for property objectIndex
     *
     * @return the value of the property objectIndex (short)
     */
    public short getObjectIndex() {
        return this.objectIndex;
    }

    /**
     * Writes the delete object record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_DELETEOBJECT);
        WMFConstants.writeLittleEndian(out, objectIndex);
    }

    /**
     * Reads a delete object record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.objectIndex = WMFConstants.readLittleEndianShort(in);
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
     * Returns the delete object record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "DeleteObject: objectIndex: " + this.objectIndex;
    }
}
