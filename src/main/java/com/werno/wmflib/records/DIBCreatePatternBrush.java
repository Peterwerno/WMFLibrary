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
import com.werno.wmflib.records.objects.DIBitmap;

/**
 * This class implements the DIB create pattern brush record
 *
 * @author Peter Werno
 */
public class DIBCreatePatternBrush extends ObjectRecord implements Record {
    /** Definitions for the style property */
    public static final short STYLE_SOLID = 0x0000;
    public static final short STYLE_NULL = 0x0001;
    public static final short STYLE_HATCHED = 0x0002;
    public static final short STYLE_PATTERN = 0x0003;
    public static final short STYLE_INDEXED = 0x0004;
    public static final short STYLE_DIBPATTERN = 0x0005;
    public static final short STYLE_DIBPATTERNPT = 0x0006;
    public static final short STYLE_PATTERN8x8 = 0x0007;
    public static final short STYLE_DIBPATTERN8x8 = 0x0008;
    public static final short STYLE_MONOPATTERN = 0x0009;

    /** Definitions for the colorUsage property */
    public static final short COLORUSAGE_RGB = 0x0000;
    public static final short COLORUSAGE_PAL = 0x0001;
    public static final short COLORUSAGE_PAL_INDICES = 0x0002;

    /** Properties */
    short style;
    short colorUsage;
    DIBitmap target;

    /**
     * Creates a new (blank) instance of DIBCreatePatternBrush. The properties
     * can then be set via the read method or the property setters.
     */
    public DIBCreatePatternBrush() {
        this.style = 0;
        this.colorUsage = 0;
        this.target = null;
    }

    /**
     * Creates a new instance of DIBCreatePatternBrush with all properties
     * preset
     *
     * @param style (short) the style (see definitios above)
     * @param colorUsage (short) the color usage as defined above
     * @param target (DIBitmap) the bitmap
     */
    public DIBCreatePatternBrush(short style, short colorUsage, DIBitmap target) {
        this.style = style;
        this.colorUsage = colorUsage;
        this.target = target;
    }

    /**
     * Setter for property style
     *
     * @param style (short) new value of property style
     */
    public void setStyle(short style) {
        this.style = style;
    }

    /**
     * Getter for property style
     *
     * @return the value of the property style (short)
     */
    public short getStyle() {
        return this.style;
    }

    /**
     * Setter for property colorUsage
     *
     * @param colorUsage (short) new value of property colorUsage
     */
    public void setColorUsage(short colorUsage) {
        this.colorUsage = colorUsage;
    }

    /**
     * Getter for property colorUsage
     *
     * @return the value of the property colorUsage (short)
     */
    public short getColorUsage() {
        return this.colorUsage;
    }

    /**
     * Setter for property target
     *
     * @param target (DIBitmap) new value of property target
     */
    public void setTarget(DIBitmap target) {
        this.target = target;
    }

    /**
     * Getter for property target
     *
     * @return the value of the property target (short)
     */
    public DIBitmap getTarget() {
        return this.target;
    }

    /**
     * Writes the content of the record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_DIBCREATEPATTERNBRUSH);

        WMFConstants.writeLittleEndian(out, this.style);
        WMFConstants.writeLittleEndian(out, this.colorUsage);
        this.target.write(out);
    }

    /**
     * Reads the content of the record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Assize size and record type have already been read
        this.style = WMFConstants.readLittleEndianShort(in);
        this.colorUsage = WMFConstants.readLittleEndianShort(in);
        this.target = new DIBitmap(in, this.colorUsage);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 5 + this.target.getSize();
    }

    /**
     * Returns the content of the record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "DIBCreatePatternBrush (" + this.style + "/" + this.colorUsage + ") " + this.target.toString();
    }
}
