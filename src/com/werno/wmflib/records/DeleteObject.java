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

    public DeleteObject() {
        this.objectIndex = 0;
    }

    public DeleteObject(short objectIndex) {
        this.objectIndex = objectIndex;
    }

    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_DELETEOBJECT);
        WMFConstants.writeLittleEndian(out, objectIndex);
    }

    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.objectIndex = WMFConstants.readLittleEndianShort(in);
    }

    public short getSize() {
        return 4;
    }

    public String toString() {
        return "DeleteObject: objectIndex: " + this.objectIndex;
    }
}
