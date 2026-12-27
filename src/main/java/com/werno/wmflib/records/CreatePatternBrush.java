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
 * CreatePatternBrush.java
 *
 * Created on: 23-Feb-2010 11:03
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the create pattern brush record
 *
 * @author Peter Werno
 */
public class CreatePatternBrush extends ObjectRecord implements Record {
    /** the properties */
    short type;
    short width;
    short height;
    short widthBytes;
    int planes;
    int bitsPixel;
    byte[] pattern;

    /**
     * Creates a new (blank) instance of CreatePatternBrush. The properties can
     * then be set via the read method or the property setters
     */
    public CreatePatternBrush() {
        this.type = 0;
        this.width = 0;
        this.height = 0;
        this.widthBytes = 0;
        this.planes = 0;
        this.bitsPixel = 0;
        this.pattern = null;
    }

    /**
     * Creates a new instance of CreatePatternBrush with all properties preset
     *
     * @param type (short) the type
     * @param width (short) the width
     * @param height (short) the height
     * @param widthBytes (short)
     * @param planes (int)
     * @param bitsPixel (int)
     * @param pattern (byte[])
     */
    public CreatePatternBrush(short type, short width, short height, short widthBytes, int planes, int bitsPixel, byte[] pattern) {
        this.type = type;
        this.width = width;
        this.height = height;
        this.widthBytes = widthBytes;
        this.planes = planes;
        this.bitsPixel = bitsPixel;
        this.pattern = pattern;
    }

    /**
     * Creates a new instance of CreatePatternBrush and reads all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CreatePatternBrush(InputStream in) throws IOException {
        this.read(in);
    }

    @Override
    public void write(OutputStream out) throws IOException {
        int size = getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEPATTERNBRUSH);
        // The Bitmap16 object
        WMFConstants.writeLittleEndian(out, type);
        WMFConstants.writeLittleEndian(out, width);
        WMFConstants.writeLittleEndian(out, height);
        WMFConstants.writeLittleEndian(out, widthBytes);
        out.write(planes);
        out.write(bitsPixel);
        // 4 bytes "Bits" field (must be ignored)
        out.write(0);
        out.write(0);
        out.write(0);
        out.write(0);

        // Reserved (18 bytes)
        for(int i=0; i<18; i++) out.write(0);

        // The pattern:
        int patternSize = (((width * bitsPixel + 15) >> 4) << 1) * height;

        if(patternSize > pattern.length) {
            for(int i=0; i<pattern.length; i++) out.write(pattern[i]);
            for(int i=pattern.length; i<patternSize; i++) out.write(0);
        }
        else {
            for(int i=0; i<patternSize; i++) out.write(pattern[i]);
        }
    }

    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.type = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        this.height = WMFConstants.readLittleEndianShort(in);
        this.widthBytes = WMFConstants.readLittleEndianShort(in);
        planes = in.read();
        bitsPixel = in.read();

        // 4 ignored bytes
        in.read();
        in.read();
        in.read();
        in.read();

        // Another 18 ignored bytes
        for(int i=0; i<18; i++) in.read();

        int patternSize = (((width * bitsPixel + 15) >> 4) << 1) * height;

        this.pattern = new byte[patternSize];

        for(int i=0; i<patternSize; i++) pattern[i] = (byte)in.read();

        if((patternSize % 2) == 1) in.read();
    }

    @Override
    public int getSize() {
        int patternSize = (((width * bitsPixel + 15) >> 4) << 1) * height;

        return 19 + (patternSize + 1) / 2;
    }

    @Override
    public String toString() {
        return "CreatePatternBrush ...";    // TODO
    }
}
