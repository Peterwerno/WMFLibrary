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
 * CreatePenIndirect.java
 * 
 * Created on: 21-Feb-2010 08:10
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the record type "Create pen indirect"
 *
 * @author Peter Werno
 */
public class CreatePenIndirect extends ObjectRecord implements Record {
    /** Pen Style definitions */
    public static final short PENSTYLE_COSMETIC = 0x0000;
    public static final short PENSTYLE_ENDCAP_ROUND = 0x0000;
    public static final short PENSTYLE_JOIN_ROUND = 0x0000;
    public static final short PENSTYLE_SOLID = 0x0000;
    public static final short PENSTYLE_DASH = 0x0001;
    public static final short PENSTYLE_DOT = 0x0002;
    public static final short PENSTYLE_DASHDOT = 0x0003;
    public static final short PENSTYLE_DASHDOTDOT = 0x0004;
    public static final short PENSTYLE_NULL = 0x0005;
    public static final short PENSTYLE_INSIDEFRAME = 0x0006;
    public static final short PENSTYLE_USERSTYLE = 0x0007;
    public static final short PENSTYLE_ALTERNATE = 0x0008;
    public static final short PENSTYLE_ENDCAP_SQUARE = 0x0100;
    public static final short PENSTYLE_ENDCAP_FLAT = 0x0200;
    public static final short PENSTYLE_JOIN_BEVEL = 0x1000;
    public static final short PENSTYLE_JOIN_MITER = 0x2000;

    /** Properties */
    private short penStyle;
    private short width;
    private Color color;

    /**
     * Creates a new (blank) instance of CreatePenIndirec. The properties can
     * then be set via the read method or the property setters.
     */
    public CreatePenIndirect() {
        this.penStyle = 0;
        this.width = 0;
        this.color = Color.BLACK;
    }

    /**
     * Creates a new instance of CreatePenIndirect
     *
     * @param penStyle (short) the pen style (see definitions above)
     * @param width (short) the pen width
     * @param color (Color) the pen color
     */
    public CreatePenIndirect(short penStyle, short width, Color color) {
        this.penStyle = penStyle;
        this.width = width;
        this.color = color;
    }

    /**
     * Writes the record to a stream
     *
     * @param os (OutputStream) the strea
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEPENINDIRECT);
        WMFConstants.writeLittleEndian(out, penStyle);
        WMFConstants.writeLittleEndian(out, width);
        out.write(0);    // height part is ignored
        out.write(0);
        // For this object, the color is stored r-g-b-zero
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);
    }

    /**
     * Reads the record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.penStyle = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        // height part (ignored)
        in.read();
        in.read();

        // color in r-g-b-zero mode
        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();

        this.color = new Color(r, g, b);
    }

    /**
     * Returns the size of this record
     *
     * @return the size (short)
     */
    public short getSize() {
        return 0x0008;
    }

    /**
     * Returns the content of the createpenindirect record in a human readable
     * format
     *
     * @return the content (String)
     */
    public String toString() {
        return "CreatePenIndirect: width: " + this.width + ", color: (" + this.color.toString() + ")";
    }
}
