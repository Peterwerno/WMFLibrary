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
 * CreateFontIndirect.java
 *
 * Created on: 22-Feb-2010 21:44
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.Font;

/**
 * This class implements the create font indirect recor
 *
 * @author Peter Werno
 */
public class CreateFontIndirect extends ObjectRecord implements Record {
    /** Properties */
    private Font font;

    /**
     * Creates a new (blank) instance of CreateFontIndirect. The font data can
     * subsequently be set via the read method or the property setters
     */
    public CreateFontIndirect() {
        this.font = null;
    }

    /**
     * Creates a new instance of CreateFontIndirect with font face name and size
     * preset, the rest set to default values
     *
     * @param faceName (String) the font face name
     * @param fontSize (short) the font size
     */
    public CreateFontIndirect(String faceName, short fontSize) {
        this.font = new Font(fontSize,
                             (short)0,
                             (short)0,
                             (short)0,
                             Font.WEIGHT_NORMAL,
                             false,
                             false,
                             false,
                             Font.CHARSET_ANSI,
                             Font.OUTPRECISION_TT,
                             Font.CLIPPRECISION_DEFAULT,
                             Font.QUALITY_DEFAULT,
                             (Font.FONTFAMILY_DONTCARE << 4) | Font.FONTPITCH_DEFAULT,
                             faceName);
    }

    /**
     * Creates a new instance of CreateFontIndirect with the font object
     * preset
     *
     * @param font (Font) the font object
     */
    public CreateFontIndirect(Font font) {
        this.font = font;
    }

    /**
     * Creates a new instance of CreateFontIndirect and reads all properties
     * from a stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CreateFontIndirect(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property font
     * 
     * @param font (Font) new value of property font
     */
    public void setFont(Font font) {
        this.font = font;
    }

    /**
     * Getter for property font
     *
     * @return the value of the property font (Font)
     */
    public Font getFont() {
        return this.font;
    }

    /**
     * Writes the content of the CreateFontIndirect record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();
        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEFONTINDIRECT);
        font.write(out);
    }

    /**
     * Reads the content of the CreateFontIndirect record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // the size and type have already been read
        this.font = new Font(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 3 + this.font.getSize();
    }

    /**
     * Returns the content of the CreateFontIndirect record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "CreateFontIndirect (" + this.font.toString() + ")";
    }
}
