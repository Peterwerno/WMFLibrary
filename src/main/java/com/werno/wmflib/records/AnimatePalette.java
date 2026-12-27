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
 * AnimatePalette.java
 *
 * Created on: 25-Feb-2010 08:35
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

import com.werno.wmflib.records.objects.Palette;
import com.werno.wmflib.records.objects.PaletteEntry;

/**
 * This class implements the animate palette record
 *
 * @author Peter Werno
 */
public class AnimatePalette extends ShapeRecord implements Record {
    /** Properties */
    Palette palette;
    short start;

    /**
     * Creates a new (blank) instance of AnimatePalette. The properties can then
     * be set via the read method or the property setters.
     */
    public AnimatePalette() {
        this.palette = null;
        this.start = 0x0300;
    }

    /**
     * Creates a new instance of AnimatePalette with all properties preset
     *
     * @param start (short) the start index into the palette
     * @param paletteEntries (PaletteEntry[]) the palette entries
     */
    public AnimatePalette(short start, PaletteEntry[] paletteEntries) {
        this.start = start;
        this.palette = new Palette(start, paletteEntries);
    }

    /**
     * Creates a new instance of AnimatePalette and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public AnimatePalette(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property start
     * 
     * @param start (short) new value of the property start
     */
    public void setStart(short start) {
        this.start = start;
        if(this.palette != null) this.palette.setStart(start);
    }

    /**
     * Getter for property start
     *
     * @return the value of the property start (short)
     */
    public short getStart() {
        return this.start;
    }

    /**
     * Setter for property paletteEntries
     *
     * @param paletteEntries (PaletteEntry[]) new value of the property paletteEntries
     */
    public void setPaletteEntries(PaletteEntry[] paletteEntries) {
        if(this.palette == null)
            this.palette = new Palette(start, paletteEntries);
        else
            this.palette.setPaletteEntries(paletteEntries);
    }

    /**
     * Getter for property paletteEntries
     *
     * @return the value of the property paletteEntries (PaletteEntry[])
     */
    public PaletteEntry[] getPaletteEntries() {
        return this.palette.getPaletteEntries();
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
     * Getter for property palette
     *
     * @return the value of the property palette (Palette)
     */
    public Palette getPalette() {
        return this.palette;
    }

    /**
     * Writes the animatepalette record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_ANIMATEPALETTE);
        this.palette.write(out);
    }

    /**
     * Reads the animatepalette record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.palette = new Palette();
        this.palette.read(in);

        this.start = this.palette.getStart();
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 3 + this.palette.getSize();
    }

    /**
     * Returns the content of the animatepalette record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "AnimatePalette: " + this.palette.toString();
    }
}
