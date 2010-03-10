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

import java.awt.Color;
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
public class DIBitmap {
    /** Definitions for the color Usage */
    public static final short COLORUSAGE_RGB = 0x0000;
    public static final short COLORUSAGE_PAL = 0x0001;
    public static final short COLORUSAGE_PAL_INDICES = 0x0002;
    
    /** Properties */
    BitmapCoreHeader coreHeader;
    BitmapInfoHeader infoHeader;

    short colorUsage;

    Color[] colors;
    short[] colorIndex;

    public DIBitmap() {
        this.coreHeader = null;
        this.infoHeader = null;
    }

    public DIBitmap(InputStream in, short colorUsage) throws IOException {
        this.read(in, colorUsage);
    }

    public void write(OutputStream out) throws IOException {
        if(this.coreHeader != null)
            this.coreHeader.write(out);
        else
            this.infoHeader.write(out);

        // TODO: Code the rest
    }

    public void read(InputStream in, short colorUsage) throws IOException {
        int headerSize = WMFConstants.readLittleEndianInt(in);

        if(headerSize == 0x000C) {
            this.coreHeader = new BitmapCoreHeader(in);
        }
        else if(headerSize == 40)
            this.infoHeader = new BitmapInfoHeader(in);
        else if(headerSize == 108)
            this.infoHeader = new BitmapV4Header(in);
        else if(headerSize == 124)
            this.infoHeader = new BitmapV5Header(in);
        else
            throw new IOException("Incorrect Bitmap Header size: " + headerSize);

        short bitCount = 0;
        if(this.coreHeader != null)
            bitCount = this.coreHeader.getBitCount();

        if(this.infoHeader != null)
            bitCount = this.infoHeader.getBitCount();

        int colorCount = 0;
        switch (bitCount) {
            default:
                colorCount = 0;
                break;

            case BitmapCoreHeader.BITCOUNT_1:
                colorCount = 2;
                break;

            case BitmapCoreHeader.BITCOUNT_2:
                colorCount = 16;
                break;

            case BitmapCoreHeader.BITCOUNT_3:
                colorCount = 256;
                break;
        }

        // Color:
        switch (colorUsage) {
            case DIBitmap.COLORUSAGE_RGB:
                this.colors = new Color[colorCount];
                for(int i=0; i<colorCount; i++) {
                    this.colors[i] = WMFConstants.readLittleEndianColorRGBQuad(in);
                }
                break;

            case DIBitmap.COLORUSAGE_PAL:
                this.colorIndex = new short[colorCount];
                for(int i=0; i<colorCount; i++) {
                    this.colorIndex[i] = WMFConstants.readLittleEndianShort(in);
                }
                break;
        }

        // Now comes the
        // TODO: Code the rest (how is the color information coded, the documentation is a bit unclear here!
    }

    public short getSize() {
        return 0;   // TODO: Code this
    }
}
