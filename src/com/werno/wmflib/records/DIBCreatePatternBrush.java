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
 * DIBCreatePatternBrush.java
 *
 * Created on: 23-Feb-2010 11:29
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the DIB create pattern brush record
 *
 * @author Peter Werno
 */
public class DIBCreatePatternBrush extends ObjectRecord implements Record {
    public DIBCreatePatternBrush() {
        throw new Error("This class hasn't been coded yet");
    }

    public void write(OutputStream out) throws IOException {
        int size = getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_DIBCREATEPATTERNBRUSH);
        throw new Error("This class hasn't been coded yet");
    }

    public void read(InputStream in) throws IOException {
        throw new Error("This class hasn't been coded yet");
    }

    public short getSize() {
        return 3;   // TODO: Code this
    }
}
