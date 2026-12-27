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
 * BitmapInfoHeader.java
 *
 * Created on 08-Mar-2010 20:46
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the BitmapInfoHeader object structure
 *
 * @author Peter Werno
 */
public class BitmapInfoHeader implements RecordObject {
    /** Definitions for the bitCount property */
    public static final short BITCOUNT_0 = 0x0000;
    public static final short BITCOUNT_1 = 0x0001;
    public static final short BITCOUNT_2 = 0x0004;
    public static final short BITCOUNT_3 = 0x0008;
    public static final short BITCOUNT_4 = 0x0010;
    public static final short BITCOUNT_5 = 0x0018;
    public static final short BITCOUNT_6 = 0x0020;
    
    /** Definitions for the compression property */
    public static final int COMPRESSION_RGB = 0x0000;
    public static final int COMPRESSION_RLE8 = 0x0001;
    public static final int COMPRESSION_RLE4 = 0x0002;
    public static final int COMPRESSION_BITFIELDS = 0x0003;
    public static final int COMPRESSION_JPEG = 0x0004;
    public static final int COMPRESSION_PNG = 0x0005;
    public static final int COMPRESSION_CMYK = 0x000B;
    public static final int COMPRESSION_CMYKRLE8 = 0x000C;
    public static final int COMPRESSION_CMYKRLE4 = 0x000D;
    
    /** The properties */
    int width;
    int height;
    short planes;
    short bitCount;
    int compression;
    int imageSize;
    int xPelsPerMeter;
    int yPelsPerMeter;
    int colorUsed;
    int colorImportant;

    /**
     * Creates a new (blank) instance of BitmapInfoHeader. The properties can
     * subsequently be set via the read method or the property setters.
     */
    public BitmapInfoHeader() {
        this.width = 0;
        this.height = 0;
        this.planes = 0;
        this.bitCount = 0;
        this.compression = 0;
        this.imageSize = 0;
        this.xPelsPerMeter = 0;
        this.yPelsPerMeter = 0;
        this.colorUsed = 0;
        this.colorImportant = 0;
    }

    /**
     * Creates a new instance of BitmapInfoHeader with all properties preset
     *
     * @param width (int) the width
     * @param height (int) the height
     * @param planes (short) the number of planes
     * @param bitCount (short) the bitCount value
     * @param compression (int) the compression id
     * @param imageSize (int) the image size
     * @param xPelsPerMeter (int) ??
     * @param yPelsPerMeter (int) ??
     * @param colorUsed (int) the color used index value
     * @param colorImportant (int) the color important index value
     */
    public BitmapInfoHeader(int width, int height, short planes, short bitCount, int compression, int imageSize, int xPelsPerMeter, int yPelsPerMeter, int colorUsed, int colorImportant) {
        this.width = width;
        this.height = height;
        this.planes = planes;
        this.bitCount = bitCount;
        this.compression = compression;
        this.imageSize = imageSize;
        this.xPelsPerMeter = xPelsPerMeter;
        this.yPelsPerMeter = yPelsPerMeter;
        this.colorUsed = colorUsed;
        this.colorImportant = colorImportant;
    }

    /**
     * Creates a new instance of BitmapInfoHeader and reads the properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public BitmapInfoHeader(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property width
     * 
     * @param width (int) new value of property width
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Getter for property width
     *
     * @return the value of the property width (int)
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Setter for property height
     *
     * @param width (int) new value of property width
     */
    public void setHeight(int height) {
        this.height = height;
    }

    /**
     * Getter for property height
     *
     * @return the value of the property height (int)
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Setter for property planes
     *
     * @param planes (short) new value of property planes
     */
    public void setPlanes(short planes) {
        this.planes = planes;
    }

    /**
     * Getter for property planes
     *
     * @return the value of the property planes (short)
     */
    public short getPlanes() {
        return this.planes;
    }

    /**
     * Setter for property bitCount
     *
     * @param bitCount (short) new value of property bitCount
     */
    public void setBitCount(short bitCount) {
        this.bitCount = bitCount;
    }

    /**
     * Getter for property bitCount
     *
     * @return the value of the property bitCount (short)
     */
    public short getBitCount() {
        return this.bitCount;
    }

    /**
     * Setter for property compression
     *
     * @param compression (int) new value of property compression
     */
    public void setCompression(int compression) {
        this.compression = compression;
    }

    /**
     * Getter for property compression
     *
     * @return the value of the property compression (int)
     */
    public int getCompression() {
        return this.compression;
    }

    /**
     * Setter for property imageSize
     *
     * @param imageSize (int) new value of property imageSize
     */
    public void setImageSize(int imageSize) {
        this.imageSize = imageSize;
    }

    /**
     * Getter for property imageSize
     *
     * @return the value of the property imageSize (int)
     */
    public int getImageSize() {
        return this.imageSize;
    }

    /**
     * Setter for property xPelsPerMeter
     *
     * @param xPelsPerMeter (int) new value of property xPelsPerMeter
     */
    public void setXPelsPerMeter(int xPelsPerMeter) {
        this.xPelsPerMeter = xPelsPerMeter;
    }

    /**
     * Getter for property xPelsPerMeter
     *
     * @return the value of the property xPelsPerMeter (int)
     */
    public int getXPelsPerMeter() {
        return this.xPelsPerMeter;
    }
    
    /**
     * Setter for property yPelsPerMeter
     *
     * @param yPelsPerMeter (int) new value of property yPelsPerMeter
     */
    public void setYPelsPerMeter(int yPelsPerMeter) {
        this.yPelsPerMeter = yPelsPerMeter;
    }

    /**
     * Getter for property yPelsPerMeter
     *
     * @return the value of the property yPelsPerMeter (int)
     */
    public int getYPelsPerMeter() {
        return this.yPelsPerMeter;
    }

    /**
     * Setter for property colorUsed
     *
     * @param colorUsed (int) new value of property colorUsed
     */
    public void setColorUsed(int colorUsed) {
        this.colorUsed = colorUsed;
    }

    /**
     * Getter for property colorUsed
     *
     * @return the value of the property colorUsed (int)
     */
    public int getColorUsed() {
        return this.colorUsed;
    }

    /**
     * Setter for property colorImportant
     *
     * @param colorImportant (int) new value of property colorImportant
     */
    public void setColorImportant(int colorImportant) {
        this.colorImportant = colorImportant;
    }

    /**
     * Getter for property colorImportant
     *
     * @return the value of the property colorImportant (int)
     */
    public int getColorImportant() {
        return this.colorImportant;
    }

    /**
     * Writes the content of the BitmapInfoHeader to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, this.width);
        WMFConstants.writeLittleEndian(out, this.height);
        WMFConstants.writeLittleEndian(out, this.planes);
        WMFConstants.writeLittleEndian(out, this.bitCount);
        WMFConstants.writeLittleEndian(out, this.compression);
        WMFConstants.writeLittleEndian(out, this.imageSize);
        WMFConstants.writeLittleEndian(out, this.xPelsPerMeter);
        WMFConstants.writeLittleEndian(out, this.yPelsPerMeter);
        WMFConstants.writeLittleEndian(out, this.colorUsed);
        WMFConstants.writeLittleEndian(out, this.colorImportant);
    }

    /**
     * Reads the content of the BitmapInfoHeader from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Assume that the size has already been read
        this.width = WMFConstants.readLittleEndianInt(in);
        this.height = WMFConstants.readLittleEndianInt(in);
        this.planes = WMFConstants.readLittleEndianShort(in);
        this.bitCount = WMFConstants.readLittleEndianShort(in);
        this.compression = WMFConstants.readLittleEndianInt(in);
        this.imageSize = WMFConstants.readLittleEndianInt(in);
        this.xPelsPerMeter = WMFConstants.readLittleEndianInt(in);
        this.yPelsPerMeter = WMFConstants.readLittleEndianInt(in);
        this.colorUsed = WMFConstants.readLittleEndianInt(in);
        this.colorImportant = WMFConstants.readLittleEndianInt(in);
    }

    /**
     * Returns the size of this object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 40;
    }

}
