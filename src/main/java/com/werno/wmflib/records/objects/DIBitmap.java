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
 * DIBitmap.java
 *
 * Created on: 27-Feb-2010 22:26
 */

package com.werno.wmflib.records.objects;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the device-independent bitmap object of the WMF
 * file structure
 *
 * @author Peter Werno
 */
public class DIBitmap {
    /** Definitions for the color Usage */
    public static final short COLORUSAGE_RGB = 0x0000;
    public static final short COLORUSAGE_PAL = 0x0001;
    public static final short COLORUSAGE_PAL_INDICES = 0x0002;
    
    /** Properties */
    BitmapCoreHeader coreHeader;
    BitmapInfoHeader infoHeader;

    short colorUsage;

    /** The red, green and blue masks (only for COMPRESSION_BITFIELDS) */
    int[] bitMasks = new int[0];
    /** The color table for COLORUSAGE_RGB */
    Color[] colors = new Color[0];
    /** The color table for COLORUSAGE_PAL */
    short[] colorIndex = new short[0];
    /** The pixels as stored in the file (rows aligned to 32 bits, usually bottom-up) */
    byte[] bits = new byte[0];

    /**
     * Creates a new, empty instance of DIBitmap
     */
    public DIBitmap() {
        // Do nothing
    }

    /**
     * Creates a new instance of DIBitmap with a color table of RGB values
     *
     * @param infoHeader (BitmapInfoHeader) the header
     * @param colors (Color[]) the color table, null or empty if there is none
     * @param bits (byte[]) the pixels, rows aligned to 32 bits
     */
    public DIBitmap(BitmapInfoHeader infoHeader, Color[] colors, byte[] bits) {
        this.infoHeader = infoHeader;
        this.colorUsage = COLORUSAGE_RGB;
        if(colors != null) this.colors = colors;
        this.bits = bits;
    }

    /**
     * Creates a new instance of DIBitmap and reads it from a stream
     *
     * @param in (InputStream) the stream, must end after the bitmap
     * @param colorUsage (short) the type of the color table
     * @throws IOException
     */
    public DIBitmap(InputStream in, short colorUsage) throws IOException {
        this.read(in, colorUsage);
    }

    /**
     * Returns the core header
     *
     * @return the header or null, if there is an info header (BitmapCoreHeader)
     */
    public BitmapCoreHeader getCoreHeader() {
        return this.coreHeader;
    }

    /**
     * Returns the info header
     *
     * @return the header or null, if there is a core header (BitmapInfoHeader)
     */
    public BitmapInfoHeader getInfoHeader() {
        return this.infoHeader;
    }

    /**
     * Returns the color table for COLORUSAGE_RGB
     *
     * @return the colors, empty if there are none (Color[])
     */
    public Color[] getColors() {
        return this.colors;
    }

    /**
     * Returns the palette indices for COLORUSAGE_PAL
     *
     * @return the indices, empty if there are none (short[])
     */
    public short[] getColorIndex() {
        return this.colorIndex;
    }

    /**
     * Returns the pixels as stored in the file
     *
     * @return the pixels (byte[])
     */
    public byte[] getBits() {
        return this.bits;
    }

    /**
     * Writes the bitmap
     *
     * @param out (OutputStream) the stream to write to
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        if(this.coreHeader != null)
            this.coreHeader.write(out);
        else
            this.infoHeader.write(out);

        for(int mask : this.bitMasks)
            WMFConstants.writeLittleEndian(out, mask);

        for(Color color : this.colors) {
            if(this.coreHeader != null) {
                // Only three bytes per color here
                out.write(color.getBlue());
                out.write(color.getGreen());
                out.write(color.getRed());
            }
            else
                WMFConstants.writeColorRGBQuad(out, color);
        }

        for(short index : this.colorIndex)
            WMFConstants.writeLittleEndian(out, index);

        out.write(this.bits);
        if((getByteCount() % 2) == 1) out.write(0);
    }

    /**
     * Reads the bitmap. It is always the last part of a record, so everything
     * after the color table belongs to the pixels.
     *
     * @param in (InputStream) the stream, must end after the bitmap
     * @param colorUsage (short) the type of the color table
     * @throws IOException
     */
    public void read(InputStream in, short colorUsage) throws IOException {
        int headerSize = WMFConstants.readLittleEndianInt(in);

        this.coreHeader = null;
        this.infoHeader = null;
        this.colorUsage = colorUsage;

        switch (headerSize) {
            case 12 -> this.coreHeader = new BitmapCoreHeader(in);
            case 40 -> this.infoHeader = new BitmapInfoHeader(in);
            case 108 -> this.infoHeader = new BitmapV4Header(in);
            case 124 -> this.infoHeader = new BitmapV5Header(in);
            default -> throw new IOException("Incorrect Bitmap Header size: " + headerSize);
        }

        // Newer headers contain the masks themselves
        boolean hasMasks = (headerSize == 40) && (this.infoHeader.getCompression() == BitmapInfoHeader.COMPRESSION_BITFIELDS);
        this.bitMasks = new int[hasMasks ? 3 : 0];
        for(int i=0; i<this.bitMasks.length; i++)
            this.bitMasks[i] = WMFConstants.readLittleEndianInt(in);

        int bitCount = (this.coreHeader != null) ? this.coreHeader.getBitCount() : this.infoHeader.getBitCount();
        int colorCount = ((bitCount > 0) && (bitCount <= 8)) ? (1 << bitCount) : 0;
        if((this.infoHeader != null) && (this.infoHeader.getColorUsed() != 0))
            colorCount = this.infoHeader.getColorUsed();
        if((colorCount < 0) || (colorCount > 65536))
            throw new IOException("Invalid number of colors: " + colorCount);

        this.colors = new Color[(colorUsage == COLORUSAGE_RGB) ? colorCount : 0];
        for(int i=0; i<this.colors.length; i++) {
            if(this.coreHeader != null) {
                int b = WMFConstants.readByte(in);
                int g = WMFConstants.readByte(in);
                int r = WMFConstants.readByte(in);
                this.colors[i] = new Color(r, g, b);
            }
            else
                this.colors[i] = WMFConstants.readLittleEndianColorRGBQuad(in);
        }

        this.colorIndex = new short[(colorUsage == COLORUSAGE_PAL) ? colorCount : 0];
        for(int i=0; i<this.colorIndex.length; i++)
            this.colorIndex[i] = WMFConstants.readLittleEndianShort(in);

        this.bits = in.readAllBytes();
    }

    /**
     * Returns the size in bytes, without padding
     *
     * @return the size (int)
     */
    private int getByteCount() {
        // The header sizes are given in bytes
        int headerSize = (this.coreHeader != null) ? this.coreHeader.getSize() : this.infoHeader.getSize();
        int colorSize = (this.coreHeader != null) ? 3 : 4;

        return headerSize + this.bitMasks.length * 4 + this.colors.length * colorSize + this.colorIndex.length * 2 + this.bits.length;
    }

    /**
     * Returns the size of the bitmap in 16 bit words
     *
     * @return the size (int)
     */
    public int getSize() {
        return (getByteCount() + 1) / 2;
    }
}
