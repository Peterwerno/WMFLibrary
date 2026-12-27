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
 * Bitmap16.java
 *
 * Created on: 26-Feb-2010 15:02
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Bitmap16 data type
 *
 * @author Peter Werno
 */
public class Bitmap16 implements RecordObject {
    // TODO: Find out definitions of the type property 

    /** The properties */
    short type;
    short width;
    short height;
    short widthBytes;
    int planes;
    int bitsPixel;
    byte[] content;

    /**
     * Creates a new (blank) instance of Bitmap16 which can then be filled via
     * the read method or the property setters.
     */
    public Bitmap16() {
        this.type = 0;
        this.width = 0;
        this.height = 0;
        this.widthBytes = 0;
        this.planes = 0;
        this.bitsPixel = 0;
        this.content = null;
    }

    /**
     * Creates a new instance of Bitmap16 with all properties preset
     *
     * @param type (short) the type
     * @param width (short) the bitmap width
     * @param height (short) the bitmap height
     * @param widthBytes (short) ??
     * @param planes (int) the no. of planes
     * @param bitsPixel (int) the bits per pixel
     * @param content (byte[]) the bitmap info
     */
    public Bitmap16(short type, short width, short height, short widthBytes, int planes, int bitsPixel, byte[] content) {
        this.type = type;
        this.width = width;
        this.height = height;
        this.widthBytes = widthBytes;
        this.planes = planes;
        this.bitsPixel = bitsPixel;
        this.content = content;
    }

    /**
     * Creates a new instance of Bitmap16 and reads in all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Bitmap16(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property type
     *
     * @param type (short) new value of property type
     */
    public void setType(short type) {
        this.type = type;
    }

    /**
     * Getter for property type
     *
     * @return the value of the property type (short)
     */
    public short getType() {
        return this.type;
    }

    /**
     * Setter for property width
     *
     * @param width (short) new value of property width
     */
    public void setWidth(short width) {
        this.width = width;
    }

    /**
     * Getter for property width
     *
     * @return the value of the property width (short)
     */
    public short getWidth() {
        return this.width;
    }

    /**
     * Setter for property height
     *
     * @param height (short) new value of property height
     */
    public void setHeight(short height) {
        this.height = height;
    }

    /**
     * Getter for property height
     *
     * @return the value of the property height (short)
     */
    public short getHeight() {
        return this.height;
    }

    /**
     * Setter for property widthBytes
     *
     * @param widthByte (short) new value of property widthBytes
     */
    public void setWidthBytes(short widthBytes) {
        this.widthBytes = widthBytes;
    }

    /**
     * Getter for property widthBytes
     *
     * @return the value of the property widthBytes (short)
     */
    public short getWidthBytes() {
        return this.widthBytes;
    }

    /**
     * Setter for property planes
     *
     * @param planes (int) new value of property planes
     */
    public void setPlanes(int planes) {
        this.planes = planes;
    }

    /**
     * Getter for property planes
     *
     * @return the value of the property planes (int)
     */
    public int getPlanes() {
        return this.planes;
    }

    /**
     * Setter for property bitsPixel
     *
     * @param bitsPixel (int) new value of property bitsPixel
     */
    public void setBitsPixel(int bitsPixel) {
        this.bitsPixel = bitsPixel;
    }

    /**
     * Getter for property bitsPixel
     *
     * @return the value of the property bitsPixel (int)
     */
    public int getBitsPixel() {
        return this.bitsPixel;
    }

    /**
     * Setter for property content
     * 
     * @param content (byte[]) new value of property content
     */
    public void setContent(byte[] content) {
        this.content = content;
    }

    /**
     * Getter for property content
     *
     * @return the value of the property content (byte[])
     */
    public byte[] getContent() {
        return this.content;
    }

    /**
     * Writes the bitmap to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, type);
        WMFConstants.writeLittleEndian(out, width);
        WMFConstants.writeLittleEndian(out, height);
        WMFConstants.writeLittleEndian(out, widthBytes);
        out.write(planes);
        out.write(bitsPixel);

        int contLen = (((width * bitsPixel + 15) >> 4) << 1) * height;

        if(contLen > content.length) {
            out.write(content);
            for(int i=content.length; i<contLen; i++)
                out.write(0);
        }
        else {
            for(int i=0; i<contLen; i++)
                out.write(content[i]);
        }

        if((contLen % 2) == 1) out.write(0);
    }

    /**
     * Reads the bitmap info from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.type = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        this.height = WMFConstants.readLittleEndianShort(in);
        this.widthBytes = WMFConstants.readLittleEndianShort(in);
        this.planes = in.read();
        this.bitsPixel = in.read();

        int contLen = (((width * bitsPixel + 15) >> 4) << 1) * height;

        this.content = new byte[contLen];

        for(int i=0; i<contLen; i++) {
            content[i] = (byte)in.read();
        }

        if((contLen % 2) == 1) in.read();
    }

    /**
     * Returns the size of the bitmap
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        int contLen = (((width * bitsPixel + 15) >> 4) << 1) * height;

        return 5 + (contLen+1) / 2;
    }
}
