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
 * Palette.java
 *
 * Created on: 25-Feb-2010 08:54
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Palette object
 *
 * @author Peter Werno
 */
public class Palette implements RecordObject {
    /** Definitions for the start property */
    public static final short START_CREATEPALETTE = 0x0300;

    /** Properties */
    private short start;
    private PaletteEntry[] paletteEntries;

    /**
     * Creates a new (blank) instance of Palette. This can then be filled via
     * the read-method or via the set/get-property methods
     */
    public Palette() {
        this.start = 0;
        this.paletteEntries = null;
    }

    /**
     * Creates a new instance of Palette from the Create Palette meta record
     *
     * @param paletteEntries (PaletteEntry[]) the palette entries
     */
    public Palette(PaletteEntry[] paletteEntries) {
        this.start = START_CREATEPALETTE;
        this.paletteEntries = paletteEntries;
    }

    /**
     * Creates a new instance of Palette and reads all the properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Palette(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Creates a new instance of Palette with preset start value and the
     * palette Entries
     *
     * @param start (short) the start value
     * @param paletteEntries (PaletteEntry[]) the palette entries
     */
    public Palette(short start, PaletteEntry[] paletteEntries) {
        this.start = start;
        this.paletteEntries = paletteEntries;
    }

    /**
     * Setter for property start
     *
     * @param start (short) the new value of the property start
     */
    public void setStart(short start) {
        this.start = start;
    }

    /**
     * Getter for the property start
     *
     * @return the value of the property start (short)
     */
    public short getStart() {
        return this.start;
    }

    /**
     * Setter for the property paletteEntries
     *
     * @param paletteEntries (PaletteEntry[]) new value of the property paletteEntries
     */
    public void setPaletteEntries(PaletteEntry[] paletteEntries) {
        this.paletteEntries = paletteEntries;
    }

    /**
     * Getter for the property paletteEntries
     *
     * @return the value of the property paletteEntries (PaletteEntry[])
     */
    public PaletteEntry[] getPaletteEntries() {
        return this.paletteEntries;
    }

    /**
     * Writes the Palette object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        // first word: start
        WMFConstants.writeLittleEndian(out, start);
        // Second word: number of entries
        WMFConstants.writeLittleEndian(out, (short)paletteEntries.length);
        // variable length: The palette entries
        for(int i=0; i<paletteEntries.length; i++) {
            paletteEntries[i].write(out);
        }
    }

    /**
     * Reads a palette object data from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // First word: the start value
        this.start = WMFConstants.readLittleEndianShort(in);
        // Second word: number of entries
        int numberOfEntries = WMFConstants.readLittleEndianUnsignedShort(in);

        this.paletteEntries = new PaletteEntry[numberOfEntries];

        for(int i=0; i<numberOfEntries; i++)
            this.paletteEntries[i] = new PaletteEntry(in);
    }

    /**
     * Returns the number of words used by this object
     *
     * @return the number of words (short)
     */
    @Override
    public int getSize() {
        int retVal = 2;

        for(int i=0; i<paletteEntries.length; i++)
            retVal += paletteEntries[i].getSize();

        return retVal;
    }
}
