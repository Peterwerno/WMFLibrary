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
 * PaletteEntry.java
 *
 * Created on: 25-Feb-2010 08:37
 */

package com.werno.wmflib.records.objects;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the palette entry object
 *
 * @author Peter
 */
public class PaletteEntry implements RecordObject {
    /** Definitions for the flag */
    public static final int PC_RESERVED = 0x01;
    public static final int PC_EXPLICIT = 0x02;
    public static final int PC_NOCOLLAPSE = 0x04;

    /** Properties */
    private Color color;
    private int flags;

    /**
     * Creates a new (blank) PaletteEntry instance which can then be filled
     * via the read method or via the set/get property methods
     */
    public PaletteEntry() {
        this.color = null;
        this.flags = 0;
    }

    /**
     * Creates a new instance of PaletteEntry with a preset color.
     *
     * @param color (Color) the color
     */
    public PaletteEntry(Color color) {
        this.color = color;
        this.flags = 0;
    }

    /**
     * Creates a new instance of PaletteEntry with preset color and flags
     *
     * @param color (Color) the color
     * @param flags (int) the flags (see definitions above)
     */
    public PaletteEntry(Color color, int flags) {
        this.color = color;
        this.flags = flags;
    }

    /**
     * Creates a new instance of PaletteEntry and reads all properties from
     * a stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public PaletteEntry(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Sets the color property
     *
     * @param color (Color) the new value of the color property
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Getter for the color property
     *
     * @return the value of the color property
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Writes the palette entry to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        // The palette entry is written in flags-b-g-r format
        out.write(this.flags);
        out.write(color.getBlue());
        out.write(color.getGreen());
        out.write(color.getRed());
    }

    /**
     * Reads the palette entry from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // The palette entry is stored in flags-b-g-r format
        this.flags = WMFConstants.readByte(in);
        int b = WMFConstants.readByte(in);
        int g = WMFConstants.readByte(in);
        int r = WMFConstants.readByte(in);

        this.color = new Color(r, g, b);
    }

    /**
     * Returns the content of this palette entry object in human readable string
     * format
     *
     * @return the content of this palette entry (String)
     */
    @Override
    public String toString() {
        StringBuilder retVal = new StringBuilder("PaletteEntry: ");
        retVal.append("R: ").append(color.getRed());
        retVal.append(", G: ").append(color.getGreen());
        retVal.append(", B: ").append(color.getBlue());
        retVal.append(", Flags:");
        if(flags == 0) retVal.append(" none");
        if((flags & PC_RESERVED) != 0) retVal.append(" reserved");
        if((flags & PC_EXPLICIT) != 0) retVal.append(" explicit");
        if((flags & PC_NOCOLLAPSE) != 0) retVal.append(" nocollapse");

        return retVal.toString();
    }

    /**
     * Returns the number of words that are used by this object
     *
     * @return the number of words (short)
     */
    @Override
    public int getSize() {
        return 2;
    }
}
