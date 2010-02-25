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

    public CreatePalette() {
        this.paletteEntries = null;
    }

    public CreatePalette(PaletteEntry[] paletteEntries) {
        this.paletteEntries = paletteEntries;
    }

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

    public short getSize() {
        return (short)(5 + (paletteEntries.length * 4));
    }

    public String toString() {
        StringBuffer retVal = new StringBuffer("CreatePalette: \r\n");
        
        for(int i=0; i<paletteEntries.length; i++) {
            retVal.append("  ").append(paletteEntries[i].toString()).append("\r\n");
        }

        return retVal.toString();
    }
}
