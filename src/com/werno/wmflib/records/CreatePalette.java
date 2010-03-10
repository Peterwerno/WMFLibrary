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
 * CreatePalette.java
 *
 * Created on: 22-Feb-2010 22:01
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.PaletteEntry;

/**
 * This class implements the create palette record
 *
 * @author Peter Werno
 */
public class CreatePalette extends ObjectRecord implements Record {
    /** The Properties */
    private PaletteEntry[] paletteEntries;

    /**
     * Creates a new (blank) instance of CreatePalette. The properties can then
     * be set via the read method or the property setters.
     */
    public CreatePalette() {
        this.paletteEntries = null;
    }

    /**
     * Creates a new instance of CreatePalette with all properties preset
     *
     * @param paletteEntries (PaletteEntry[]) the palette entries
     */
    public CreatePalette(PaletteEntry[] paletteEntries) {
        this.paletteEntries = paletteEntries;
    }

    /**
     * Creates a new instance of CreatePalette and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CreatePalette(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property paletteEntries
     *
     * @param paletteEntries (PaletteEntry[]) new value of property paletteEntries
     */
    public void setPaletteEntries(PaletteEntry[] paletteEntries) {
        this.paletteEntries = paletteEntries;
    }

    /**
     * Getter for property paletteEntries
     *
     * @return the value of the property paletteEntries (PaletteEntry[])
     */
    public PaletteEntry[] getPaletteEntries() {
        return this.paletteEntries;
    }

    /**
     * Writes the content of the CreatePalette record to a stream
     * 
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEPALETTE);

        // The Start value must be 0x0300 when used with CreatePalette
        WMFConstants.writeLittleEndian(out, (short)0x0300);
        // Write the number of entries
        WMFConstants.writeLittleEndian(out, (short)paletteEntries.length);

        for(int i=0; i<paletteEntries.length; i++) {
            PaletteEntry pal = paletteEntries[i];
            
            pal.write(out);
        }
    }

    /**
     * Reads the content of a CreatePalette record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        short start = WMFConstants.readLittleEndianShort(in);
        short numberOfEntries = WMFConstants.readLittleEndianShort(in);
        paletteEntries = new PaletteEntry[numberOfEntries];

        for(int i=0; i<numberOfEntries; i++) {
            PaletteEntry pal = new PaletteEntry();
            pal.read(in);

            this.paletteEntries[i] = pal;
        }
    }

    /**
     * Returns the size of the create palette record
     *
     * @return the size (short)
     */
    public short getSize() {
        return (short)(5 + (paletteEntries.length * 4));
    }

    /**
     * Returns the content of the record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        StringBuffer retVal = new StringBuffer("CreatePalette: \r\n");
        
        for(int i=0; i<paletteEntries.length; i++) {
            retVal.append("  ").append(paletteEntries[i].toString()).append("\r\n");
        }

        return retVal.toString();
    }
}
