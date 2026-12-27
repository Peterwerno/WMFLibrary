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
 * DIBStretchBLT.java
 *
 * Created on: 17-Mar-2010 22:03
 */

package com.werno.wmflib.records;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.DIBitmap;

/**
 * This class implements the DIB Stretch BLT Record
 *
 * @author Peter Werno
 */
public class DIBStretchBLT extends ShapeRecord implements Record {
    /** Properties */
    int rasterOperation;
    short xSrc;
    short ySrc;
    short srcWidth;
    short srcHeight;
    short xDest;
    short yDest;
    short destWidth;
    short destHeight;
    DIBitmap target;

    /**
     * Creates a new (blank) instance of DIBStretchBLT. The properties can then
     * be set via the read method or the property setters.
     */
    public DIBStretchBLT() {
        this.rasterOperation = 0;
        this.xSrc = 0;
        this.ySrc = 0;
        this.srcWidth = 0;
        this.srcHeight = 0;
        this.xDest = 0;
        this.yDest = 0;
        this.destWidth = 0;
        this.destHeight = 0;
        this.target = null;
    }

    /**
     * Creates a new instance of DIBStretchBLT with all properties preset.
     *
     * @param colorUsage
     * @param xSrc
     * @param ySrc
     * @param srcWidth
     * @param srcHeight
     * @param xDest
     * @param yDest
     * @param destWidth
     * @param destHeight
     * @param dib
     */
    public DIBStretchBLT(int rasterOperation, short xSrc, short ySrc, short srcWidth, short srcHeight, short xDest, short yDest, short destWidth, short destHeight, DIBitmap target) {
        this.rasterOperation = rasterOperation;
        this.xSrc = xSrc;
        this.ySrc = ySrc;
        this.srcWidth = srcWidth;
        this.srcHeight = srcHeight;
        this.xDest = xDest;
        this.yDest = yDest;
        this.destWidth = destWidth;
        this.destHeight = destHeight;
        this.target = target;
    }

    /**
     * Creates a new instance of DIBStretchBLT and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public DIBStretchBLT(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property rasterOperation
     *
     * @param rasterOperation (int) new value of property rasterOperation
     */
    public void setRasterOperation(int rasterOperation) {
        this.rasterOperation = rasterOperation;
    }

    /**
     * Getter for property rasterOperation
     *
     * @return the value of the property rasterOperation (int)
     */
    public int getRasterOperation() {
        return this.rasterOperation;
    }

    /**
     * Setter for the property xSrc
     *
     * @param xSrc (short) new value of the property xSrc
     */
    public void setXSrc(short xSrc) {
        this.xSrc = xSrc;
    }

    /**
     * Getter for the property xSrc
     *
     * @return the value of the property xSrc (short)
     */
    public short getXSrc() {
        return this.xSrc;
    }

    /**
     * Setter for the property ySrc
     *
     * @param ySrc (short) new value of the property ySrc
     */
    public void setYSrc(short ySrc) {
        this.ySrc = ySrc;
    }

    /**
     * Getter for the property ySrc
     *
     * @return the value of the property ySrc (short)
     */
    public short getYSrc() {
        return this.ySrc;
    }

    /**
     * Setter for the property srcWidth
     *
     * @param srcWidth (short) new value of the property srcWidth
     */
    public void setSrcWidth(short srcWidth) {
        this.srcWidth = srcWidth;
    }

    /**
     * Getter for the property srcWidth
     *
     * @return the value of the property srcWidth (short)
     */
    public short getSrcWidth() {
        return this.srcWidth;
    }

    /**
     * Setter for the property srcHeight
     *
     * @param srcHeight (short) new value of the property srcHeight
     */
    public void setSrcHeight(short srcHeight) {
        this.srcHeight = srcHeight;
    }

    /**
     * Getter for the property srcHeight
     *
     * @return the value of the property srcHeight (short)
     */
    public short getSrcHeight() {
        return this.srcHeight;
    }

    /**
     * Setter for the property xDest
     *
     * @param xDest (short) new value of the property xDest
     */
    public void setXDest(short xDest) {
        this.xDest = xDest;
    }

    /**
     * Getter for the property xDest
     *
     * @return the value of the property xDest (short)
     */
    public short getXDest() {
        return this.xDest;
    }

    /**
     * Setter for the property yDest
     *
     * @param yDest (short) new value of the property yDest
     */
    public void setYDest(short yDest) {
        this.yDest = yDest;
    }

    /**
     * Getter for the property yDest
     *
     * @return the value of the property yDest (short)
     */
    public short getYDest() {
        return this.yDest;
    }

    /**
     * Setter for the property destWidth
     *
     * @param destWidth (short) new value of the property destWidth
     */
    public void setDestWidth(short destWidth) {
        this.destWidth = destWidth;
    }

    /**
     * Getter for the property destWidth
     *
     * @return the value of the property destWidth (short)
     */
    public short getDestWidth() {
        return this.destWidth;
    }

    /**
     * Setter for the property destHeight
     *
     * @param destHeight (short) new value of the property destHeight
     */
    public void setDestHeight(short destHeight) {
        this.destHeight = destHeight;
    }

    /**
     * Getter for the property destHeight
     *
     * @return the value of the property destHeight (short)
     */
    public short getDestHeight() {
        return this.destHeight;
    }

    /**
     * Setter for property target
     *
     * @param target (DIBitmap) new value of property target
     */
    public void setTarget(DIBitmap target) {
        this.target = target;
    }

    /**
     * Getter for property target
     *
     * @return the value of the property target (DIBitmap)
     */
    public DIBitmap getTarget() {
        return this.target;
    }

    /**
     * Writes the content of the DIBStretchBLT record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_STRETCHBLT);

        WMFConstants.writeLittleEndian(out, this.rasterOperation);
        WMFConstants.writeLittleEndian(out, this.srcHeight);
        WMFConstants.writeLittleEndian(out, this.srcWidth);
        WMFConstants.writeLittleEndian(out, this.ySrc);
        WMFConstants.writeLittleEndian(out, this.xSrc);
        if(this.target == null) WMFConstants.writeLittleEndian(out, (short)0);
        WMFConstants.writeLittleEndian(out, this.destHeight);
        WMFConstants.writeLittleEndian(out, this.destWidth);
        WMFConstants.writeLittleEndian(out, this.yDest);
        WMFConstants.writeLittleEndian(out, this.xDest);
        if(this.target != null) this.target.write(out);
    }

    /**
     * Reads the content of a DIBStretchBLT record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        // Problem is: We need the size here in order to determine wether
        // the BitBLT operation is with or without bitmap.
        // Therefore, read everything into a byte array, determine size,
        // and then read the correct stuff

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int b = in.read();
        while(b >= 0) {
            baos.write(b);
            int avail = in.available();
            byte[] buffer = new byte[avail];
            int rd = in.read(buffer);
            baos.write(buffer, 0, rd);
            b = in.read();
        }

        byte[] buffer = baos.toByteArray();
        in = new ByteArrayInputStream(buffer);

        if(buffer.length > 28) {
            this.rasterOperation = WMFConstants.readLittleEndianInt(in);
            this.srcHeight = WMFConstants.readLittleEndianShort(in);
            this.srcWidth = WMFConstants.readLittleEndianShort(in);
            this.ySrc = WMFConstants.readLittleEndianShort(in);
            this.xSrc = WMFConstants.readLittleEndianShort(in);
            this.destHeight = WMFConstants.readLittleEndianShort(in);
            this.destWidth = WMFConstants.readLittleEndianShort(in);
            this.yDest = WMFConstants.readLittleEndianShort(in);
            this.xDest = WMFConstants.readLittleEndianShort(in);
            this.target = new DIBitmap(in, (short)0);  // ATTENTION: color usage isn't set
        }
        else {
            this.rasterOperation = WMFConstants.readLittleEndianInt(in);
            this.srcHeight = WMFConstants.readLittleEndianShort(in);
            this.srcWidth = WMFConstants.readLittleEndianShort(in);
            this.ySrc = WMFConstants.readLittleEndianShort(in);
            this.xSrc = WMFConstants.readLittleEndianShort(in);
            WMFConstants.readLittleEndianShort(in);
            this.destHeight = WMFConstants.readLittleEndianShort(in);
            this.destWidth = WMFConstants.readLittleEndianShort(in);
            this.yDest = WMFConstants.readLittleEndianShort(in);
            this.xDest = WMFConstants.readLittleEndianShort(in);
            this.target = null;
        }
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        if(this.target == null)
            return 14;

        return 13 + this.target.getSize();
    }

    /**
     * Returns the content of the DIBStretchBLT record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "DIBStretchBLT:";
    }
}
