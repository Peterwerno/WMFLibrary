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
 * SelectPalette.java
 *
 * Created on: 23-Feb-2010 11:35
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the select palette record
 *
 * @author Peter Werno
 */
public class SelectPalette extends ShapeRecord implements Record {
    /** Properties */
    short palette;

    public SelectPalette() {
        this.palette = 0;
    }

    public SelectPalette(short palette) {
        this.palette = palette;
    }

    public void setPalette(short palette) {
        this.palette = palette;
    }

    public short getPalette() {
        return this.palette;
    }

    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SELECTPALETTE);
        WMFConstants.writeLittleEndian(out, palette);
    }

    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.palette = WMFConstants.readLittleEndianShort(in);
    }

    public short getSize() {
        return 4;
    }

    public String toString() {
        return "SelectPalette: palette: " + this.palette;
    }
}
