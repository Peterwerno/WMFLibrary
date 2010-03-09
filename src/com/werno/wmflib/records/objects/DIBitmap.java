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
 * DIBitmap.java
 *
 * Created on: 27-Feb-2010 22:26
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the device-independent bitmap object of the WMF
 * file structure
 *
 * @author Peter Werno
 */
public class DIBitmap implements RecordObject {
    /** Properties */
    BitmapCoreHeader coreHeader;
    BitmapInfoHeader infoHeader;

    public DIBitmap() {
        this.coreHeader = null;
        this.infoHeader = null;
    }

    public DIBitmap(InputStream in) throws IOException {
        this.read(in);
    }

    public void write(OutputStream out) throws IOException {
        if(this.coreHeader != null)
            this.coreHeader.write(out);
        else
            this.infoHeader.write(out);

        // TODO: Code the rest
    }

    public void read(InputStream in) throws IOException {
        int headerSize = WMFConstants.readLittleEndianInt(in);

        if(headerSize == 0x000C) {
            this.coreHeader = new BitmapCoreHeader();
            this.coreHeader.read(in);
        }
        else {
            this.infoHeader = new BitmapInfoHeader();
            this.infoHeader.read(in);
        }
        // TODO: Code the rest (how is the color information coded, the documentation is a bit unclear here!
    }

    public short getSize() {
        return 0;   // TODO: Code this
    }
}
