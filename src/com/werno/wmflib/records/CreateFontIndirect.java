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

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the create font indirect recor
 *
 * @author Peter Werno
 */
public class CreateFontIndirect extends ObjectRecord implements Record {
    /** Definitions for charset */
    public static final int CHARSET_ANSI = 0x00;
    public static final int CHARSET_DEFAULT = 0x01;
    public static final int CHARSET_SYMBOL = 0x02;
    public static final int CHARSET_MAC = 0x4D;
    public static final int CHARSET_SHIFTJIS = 0x80;
    public static final int CHARSET_HANGUL = 0x81;
    public static final int CHARSET_JOHAB = 0x82;
    public static final int CHARSET_GB2312 = 0x86;
    public static final int CHARSET_CHINESEBIG5 = 0x88;
    public static final int CHARSET_GREEK = 0xA1;
    public static final int CHARSET_TURKISH = 0xA2;
    public static final int CHARSET_VIETNAMESE = 0xA3;
    public static final int CHARSET_HEBREW = 0xB1;
    public static final int CHARSET_ARABIC = 0xB2;
    public static final int CHARSET_BALTIC = 0xBA;
    public static final int CHARSET_RUSSIAN = 0xCC;
    public static final int CHARSET_THAI = 0xDE;
    public static final int CHARSET_EASTEUROPE = 0xEE;
    public static final int CHARSET_OEM = 0xFF;

    /** Definitions for outprecision */
    public static final int OUTPRECISION_DEFAULT = 0x00;
    public static final int OUTPRECISION_STRING = 0x01;
    public static final int OUTPRECISION_STROKE = 0x03;
    public static final int OUTPRECISION_TT = 0x04;
    public static final int OUTPRECISION_DEVICE = 0x05;
    public static final int OUTPRECISION_RASTER = 0x06;
    public static final int OUTPRECISION_TT_ONLY = 0x07;
    public static final int OUTPRECISION_OUTLINE = 0x08;
    public static final int OUTPRECISION_SCREEN_OUTLINE = 0x09;
    public static final int OUTPRECISION_PS_ONLY = 0x0A;

    /** Definitions for clipprecision */
    public static final int CLIPPRECISION_DEFAULT = 0x00;
    public static final int CLIPPRECISION_CHARACTER = 0x01;
    public static final int CLIPPRECISION_STROKE = 0x02;
    public static final int CLIPPRECISION_LH_ANGLES = 0x10;
    public static final int CLIPPRECISION_TT_ALWAYS = 0x20;
    public static final int CLIPPRECISION_DFA_DISABLE = 0x40;
    public static final int CLIPPRECISION_EMBEDDED = 0x80;

    /** Definitions for quality */
    public static final int QUALITY_DEFAULT = 0x00;
    public static final int QUALITY_DRAFT = 0x01;
    public static final int QUALITY_PROOF = 0x02;
    public static final int QUALITY_NONANTIALIASED = 0x03;
    public static final int QUALITY_ANTIALIASED = 0x04;
    public static final int QUALITY_CLEARTYPE = 0x05;

    /** Definitions for family and pitch */
    public static final int FONTFAMILY_DONTCARE = 0x00;
    public static final int FONTFAMILY_ROMAN = 0x01;
    public static final int FONTFAMILY_SWISS = 0x02;
    public static final int FONTFAMILY_MODERN = 0x03;
    public static final int FONTFAMILY_SCRIPT = 0x04;
    public static final int FONTFAMILY_DECORATIVE = 0x05;

    public static final int FONTPITCH_DEFAULT = 0;
    public static final int FONTPITCH_FIXED = 1;
    public static final int FONTPITCH_VARIABLE = 2;

    /** Definitions for the weight */
    public static final short WEIGHT_NORMAL = 400;
    public static final short WEIGHT_BOLD = 700;

    /** Properties */
    private short fontHeight;
    private short fontWidth;
    private short escapement;
    private short orientation;
    private short weight;
    private boolean italic;
    private boolean underline;
    private boolean strikeout;
    private int charSet;
    private int outPrecision;
    private int clipPrecision;
    private int quality;
    private int pitchAndFamily;
    private String faceName;

    public CreateFontIndirect() {
        this.fontHeight = 8;
        this.fontWidth = 0;
        this.escapement = 0;
        this.orientation = 0;
        this.weight = WEIGHT_NORMAL;
        this.italic = false;
        this.underline = false;
        this.strikeout = false;
        this.charSet = CHARSET_ANSI;
        this.outPrecision = OUTPRECISION_TT;
        this.clipPrecision = CLIPPRECISION_DEFAULT;
        this.quality = QUALITY_DEFAULT;
        this.pitchAndFamily = FONTFAMILY_DECORATIVE;
        this.faceName = "arial";
    }

    public CreateFontIndirect(String faceName, short fontSize) {
        this.fontHeight = fontSize;
        this.fontWidth = 0;
        this.escapement = 0;
        this.orientation = 0;
        this.weight = WEIGHT_NORMAL;
        this.italic = false;
        this.underline = false;
        this.strikeout = false;
        this.charSet = CHARSET_ANSI;
        this.outPrecision = OUTPRECISION_TT;
        this.clipPrecision = CLIPPRECISION_DEFAULT;
        this.quality = QUALITY_DEFAULT;
        this.pitchAndFamily = FONTFAMILY_DECORATIVE;
        this.faceName = faceName;
    }

    public void write(OutputStream out) throws IOException {
        int size = this.getSize();
        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEFONTINDIRECT);
        WMFConstants.writeLittleEndian(out, fontHeight);
        WMFConstants.writeLittleEndian(out, fontWidth);
        WMFConstants.writeLittleEndian(out, escapement);
        WMFConstants.writeLittleEndian(out, orientation);
        WMFConstants.writeLittleEndian(out, weight);
        out.write((italic?0x01:0x00));
        out.write((underline?0x01:0x00));
        out.write((strikeout?0x01:0x00));
        out.write(charSet);
        out.write(outPrecision);
        out.write(clipPrecision);
        out.write(quality);
        out.write(pitchAndFamily);

        byte[] name = faceName.getBytes();

        size = name.length;
        if(size > 31) size = 31;

        for(int i=0; i<size; i++) {
            out.write(name[i]);
        }
        out.write(0);
        if((size%2) == 0) out.write(0);
    }

    public void read(InputStream in) throws IOException {
        // the size and type have already been read
        this.fontHeight = WMFConstants.readLittleEndianShort(in);
        this.fontWidth = WMFConstants.readLittleEndianShort(in);
        this.escapement = WMFConstants.readLittleEndianShort(in);
        this.orientation = WMFConstants.readLittleEndianShort(in);
        this.weight = WMFConstants.readLittleEndianShort(in);
        this.italic = in.read() == 1;
        this.underline = in.read() == 1;
        this.strikeout = in.read() == 1;
        this.charSet = in.read();
        this.outPrecision = in.read();
        this.clipPrecision = in.read();
        this.quality = in.read();
        this.pitchAndFamily = in.read();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int b = in.read();
        while(b != 0) {
            baos.write(b);
            b = in.read();
        }

        byte[] name = baos.toByteArray();

        if((name.length%2) == 1) in.read();
        this.faceName = new String(name);
    }

    public short getSize() {
        if(faceName == null)
            return 13;
        int faceLen = faceName.getBytes().length;

        if(faceLen>31) faceLen = 31;
        return (short)(13 + (faceLen) / 2);
    }

    public String toString() {
        return "CreateFontIndirect (" + this.faceName + ") size: " + this.fontHeight;
    }
}
