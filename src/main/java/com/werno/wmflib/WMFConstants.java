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
 * WMFConstants.java
 *
 * Created on: 20-Feb-2010 21:40
 */

package com.werno.wmflib;

import java.awt.Color;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/**
 * This class contains certain definitions and generically used functions
 * for the WMF Library
 *
 * @author Peter Werno
 */
public class WMFConstants {
    /**
     * The character set of texts in WMF files (ANSI). Must not depend on the
     * platform, as Java uses UTF-8 as default nowadays.
     */
    public static final Charset ANSI = Charset.forName("windows-1252");

    public static final short WMF_RECORD_EOF = 0x0000;
    public static final short WMF_RECORD_REALIZEPALETTE = 0x0035;
    public static final short WMF_RECORD_SETPALENTRIES = 0x0037;
    public static final short WMF_RECORD_SETBKMODE = 0x0102;
    public static final short WMF_RECORD_SETMAPMODE = 0x0103;
    public static final short WMF_RECORD_SETROP2 = 0x0104;
    public static final short WMF_RECORD_SETRELABS = 0x0105;
    public static final short WMF_RECORD_SETPOLYFILLMODE = 0x0106;
    public static final short WMF_RECORD_SETSTRETCHBLTMODE = 0x0107;
    public static final short WMF_RECORD_SETTEXTCHAREXTRA = 0x0108;
    public static final short WMF_RECORD_RESTOREDC = 0x0127;
    public static final short WMF_RECORD_RESIZEPALETTE = 0x0139;
    public static final short WMF_RECORD_DIBCREATEPATTERNBRUSH = 0x0142;
    public static final short WMF_RECORD_SETLAYOUT = 0x0149;
    public static final short WMF_RECORD_SETBKCOLOR = 0x0201;
    public static final short WMF_RECORD_SETTEXTCOLOR = 0x0209;
    public static final short WMF_RECORD_OFFSETVIEWPORTORG = 0x0211;
    public static final short WMF_RECORD_LINETO = 0x0213;
    public static final short WMF_RECORD_MOVETO = 0x0214;
    public static final short WMF_RECORD_OFFSETCLIPRGN = 0x0220;
    public static final short WMF_RECORD_FILLREGION = 0x0228;
    public static final short WMF_RECORD_SETMAPPERFLAGS = 0x0231;
    public static final short WMF_RECORD_SELECTPALETTE = 0x0234;
    public static final short WMF_RECORD_POLYGON = 0x0324;
    public static final short WMF_RECORD_POLYLINE = 0x0325;
    public static final short WMF_RECORD_SETTEXTJUSTIFICATION = 0x020A;
    public static final short WMF_RECORD_SETWINDOWORG = 0x020B;
    public static final short WMF_RECORD_SETWINDOWEXT = 0x020C;
    public static final short WMF_RECORD_SETVIEWPORTORG = 0x020D;
    public static final short WMF_RECORD_SETVIEWPORTEXT = 0x020E;
    public static final short WMF_RECORD_OFFSETWINDOWORG = 0x020F;
    public static final short WMF_RECORD_SCALEWINDOWEXT = 0x0410;
    public static final short WMF_RECORD_SCALEVIEWPORTEXT = 0x0412;
    public static final short WMF_RECORD_EXCLUDECLIPRECT = 0x0415;
    public static final short WMF_RECORD_INTERSECTCLIPRECT = 0x0416;
    public static final short WMF_RECORD_ELLIPSE = 0x0418;
    public static final short WMF_RECORD_FLOODFILL = 0x0419;
    public static final short WMF_RECORD_FRAMEREGION = 0x0429;
    public static final short WMF_RECORD_ANIMATEPALETTE = 0x0436;
    public static final short WMF_RECORD_TEXTOUT = 0x0521;
    public static final short WMF_RECORD_POLYPOLYGON = 0x0538;
    public static final short WMF_RECORD_EXTFLOODFILL = 0x0548;
    public static final short WMF_RECORD_RECTANGLE = 0x041B;
    public static final short WMF_RECORD_SETPIXEL = 0x041F;
    public static final short WMF_RECORD_ROUNDRECT = 0x061C;
    public static final short WMF_RECORD_PATBLT = 0x061D;
    public static final short WMF_RECORD_SAVEDC = 0x001E;
    public static final short WMF_RECORD_PIE = 0x081A;
    public static final short WMF_RECORD_STRETCHBLT = 0x0B23;
    public static final short WMF_RECORD_ESCAPE = 0x0626;
    public static final short WMF_RECORD_INVERTREGION = 0x012A;
    public static final short WMF_RECORD_PAINTREGION = 0x012B;
    public static final short WMF_RECORD_SELECTCLIPREGION = 0x012C;
    public static final short WMF_RECORD_SELECTOBJECT = 0x012D;
    public static final short WMF_RECORD_SETTEXTALIGN = 0x012E;
    public static final short WMF_RECORD_ARC = 0x0817;
    public static final short WMF_RECORD_CHORD = 0x0830;
    public static final short WMF_RECORD_BITBLT = 0x0922;
    public static final short WMF_RECORD_EXTTEXTOUT = 0x0A32;
    public static final short WMF_RECORD_SETDIBTODEV = 0x0D33;
    public static final short WMF_RECORD_DIBBITBLT = 0x0940;
    public static final short WMF_RECORD_DIBSTRETCHBLT = 0x0B41;
    public static final short WMF_RECORD_STRETCHDIB = 0x0F43;
    public static final short WMF_RECORD_DELETEOBJECT = 0x01F0;
    public static final short WMF_RECORD_CREATEPALETTE = 0x00F7;
    public static final short WMF_RECORD_CREATEPATTERNBRUSH = 0x01F9;
    public static final short WMF_RECORD_CREATEPENINDIRECT = 0x02FA;
    public static final short WMF_RECORD_CREATEFONTINDIRECT = 0x02FB;
    public static final short WMF_RECORD_CREATEBRUSHINDIRECT = 0x02FC;
    public static final short WMF_RECORD_CREATEREGION = 0x06FF;

    /**
     * Write a 16bit (short) value in little endian format to a stream
     *
     * @param os (OutputStream) the stream
     * @param original (short) the original value
     * @throws IOException
     */
    public static void writeLittleEndian(OutputStream os, short original) throws IOException {
        int lowByte = (int)(original) & 0x000000FF;
        int highByte = ((int)(original) & 0x0000FF00) >> 8;

        os.write(lowByte);
        os.write(highByte);
    }

    /**
     * Write a 32bit integer value in little endian format to a stream
     *
     * @param os (OutputStream) the stream
     * @param original (int) the original value
     * @throws IOException
     */
    public static void writeLittleEndian(OutputStream os, int original) throws IOException {
        int byte1 = (int)(original) & 0x000000FF;
        int byte2 = ((int)(original) & 0x0000FF00) >> 8;
        int byte3 = ((int)(original) & 0x00FF0000) >> 16;
        int byte4 = ((int)original >> 24) & 0x000000FF;

        os.write(byte1);
        os.write(byte2);
        os.write(byte3);
        os.write(byte4);
    }

    /**
     * Writes a color value to a stream in RGBQuad format
     *
     * @param os (OutputStream) the stream
     * @param color (Color) the color
     * @throws IOException
     */
    public static void writeColorRGBQuad(OutputStream os, Color color) throws IOException {
        os.write(color.getBlue());
        os.write(color.getGreen());
        os.write(color.getRed());
        os.write(0);
    }

    /**
     * Writes a color value to the stream in ColorRef format
     *
     * @param out (OutputStream) the stream
     * @param color (Color) the color
     * @throws IOException
     */
    public static void writeColorRef(OutputStream out, Color color) throws IOException {
        out.write(color.getRed());
        out.write(color.getGreen());
        out.write(color.getBlue());
        out.write(0);
    }

    /**
     * Reads a 16 bit short value in little endian format from an input stream
     *
     * @param in (InputStream) the stream
     * @return the short value (short)
     * @throws IOException
     */
    public static short readLittleEndianShort(InputStream in) throws IOException {
        int lowByte = readByte(in);
        int highByte = readByte(in);

        return (short)((highByte << 8) | lowByte);
    }

    /**
     * Reads an unsigned 16 bit value, e.g. a length or a count
     *
     * @param in (InputStream) the stream to read from
     * @return the value, 0 to 65535 (int)
     * @throws IOException
     */
    public static int readLittleEndianUnsignedShort(InputStream in) throws IOException {
        return readLittleEndianShort(in) & 0x0000FFFF;
    }

    /**
     * Reads a single byte
     *
     * @param in (InputStream) the stream to read from
     * @return the value, 0 to 255 (int)
     * @throws EOFException if the stream has ended
     * @throws IOException
     */
    public static int readByte(InputStream in) throws IOException {
        int value = in.read();
        if(value < 0) throw new EOFException("Unexpected end of WMF data");

        return value;
    }

    /**
     * Reads exactly the given number of bytes
     *
     * @param in (InputStream) the stream to read from
     * @param length (int) the number of bytes
     * @return the data (byte[])
     * @throws EOFException if the stream ends too early
     * @throws IOException
     */
    public static byte[] readBytes(InputStream in, int length) throws IOException {
        if(length < 0) throw new IOException("Invalid length in WMF data: " + length);

        byte[] data = in.readNBytes(length);
        if(data.length < length) throw new EOFException("Unexpected end of WMF data");

        return data;
    }

    /**
     * Reads a 32 bit integer value in little endian format from an input stream
     *
     * @param in (InputStream) the stream
     * @return the int value (int)
     * @throws IOException
     */
    public static int readLittleEndianInt(InputStream in) throws IOException {
        int low = readLittleEndianUnsignedShort(in);
        int high = readLittleEndianUnsignedShort(in);

        return (high << 16) | low;
    }

    /**
     * Reads a color object in ColorRef style from a stream
     *
     * @param in (InputStream) the stream
     * @return the color object (Color)
     * @throws IOException
     */
    public static Color readLittleEndianColorRef(InputStream in) throws IOException {
        int r = readByte(in);
        int g = readByte(in);
        int b = readByte(in);
        readByte(in);

        return new Color(r, g, b);
    }

    /**
     * Reads a color object in RGBQuad style from a stream
     *
     * @param in (InputStream) the stream
     * @return the color object (Color)
     * @throws IOException
     */
    public static Color readLittleEndianColorRGBQuad(InputStream in) throws IOException {
        int b = readByte(in);
        int g = readByte(in);
        int r = readByte(in);
        readByte(in);

        return new Color(r, g, b);
    }

    /**
     * Reads a byte array from a stream and ensures that all buffer bytes have
     * been read
     *
     * @param in (InputStream) the stream
     * @param buffer (byte[]) the buffer
     * @throws IOException
     */
    public static void readLittleEndian(InputStream in, byte[] buffer) throws IOException {
        readLittleEndian(in, buffer, buffer.length);
    }

    /**
     * Reads a byte array from a stream and ensures that all buffer bytes have
     * been read
     *
     * @param in (InputStream) the stream
     * @param buffer (byte[]) the buffer
     * @param length (int) the number of bytes that should be read
     * @throws IOException
     */
    public static void readLittleEndian(InputStream in, byte[] buffer, int length) throws IOException {
        if(in.readNBytes(buffer, 0, length) < length)
            throw new EOFException("Unexpected end of WMF data");
    }
}
