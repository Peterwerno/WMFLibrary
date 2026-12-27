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
import com.werno.wmflib.records.objects.Palette;
import com.werno.wmflib.records.objects.PaletteEntry;

/**
 * This class implements the create palette record
 *
 * @author Peter Werno
 */
public class CreatePalette extends ObjectRecord implements Record {
    /** The Properties */
    private Palette palette;

    /**
     * Creates a new (blank) instance of CreatePalette. The properties can then
     * be set via the read method or the property setters.
     */
    public CreatePalette() {
        this.palette = null;
    }

    /**
     * Creates a new instance of CreatePalette with all properties preset
     *
     * @param paletteEntries (PaletteEntry[]) the palette entries
     */
    public CreatePalette(PaletteEntry[] paletteEntries) {
        this.palette = new Palette(Palette.START_CREATEPALETTE, paletteEntries);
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
     * Setter for property palette
     *
     * @param palette (Palette) new value of property palette
     */
    public void setPalette(Palette palette) {
        this.palette = palette;
    }

    /**
     * Getter for property paletteEntries
     *
     * @return the value of the property paletteEntries (PaletteEntry[])
     */
    public Palette getPalette() {
        return this.palette;
    }

    /**
     * Writes the content of the CreatePalette record to a stream
     * 
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEPALETTE);

        this.palette.write(out);
    }

    /**
     * Reads the content of a CreatePalette record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.palette = new Palette(in);
    }

    /**
     * Returns the size of the create palette record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 3 + palette.getSize();
    }

    /**
     * Returns the content of the record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "CreatePalette: \r\n" + this.palette.toString();
    }
}
