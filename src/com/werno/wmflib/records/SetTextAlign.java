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

    /** Properties */
    short alignmentMode;

    public SetTextAlign() {
        this.alignmentMode = ALIGNMENT_LEFT;
    }

    public SetTextAlign(short alignmentMode) {
        this.alignmentMode = alignmentMode;
    }

    public void setAlignmentMode(short alignmentMode) {
        this.alignmentMode = alignmentMode;
    }

    public short getAlignmentMode() {
        return this.alignmentMode;
    }

    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETTEXTALIGN);
        WMFConstants.writeLittleEndian(out, alignmentMode);
        out.write(0);
        out.write(0);
    }

    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.alignmentMode = WMFConstants.readLittleEndianShort(in);
        in.read();
        in.read();
    }

    public short getSize() {
        return 5;
    }

    public String toString() {
        return "SetTextAlign alignmentMode: " + this.alignmentMode;
    }
}
