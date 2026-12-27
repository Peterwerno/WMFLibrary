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
 * SetDIBToDev.java
 *
 * Created on: 16-Mar-2010 21:26
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.DIBitmap;

/**
 * This class implements the set DIB to Dev record
 *
 * @author Peter Werno
 */
public class SetDIBToDev extends ShapeRecord implements Record {
    /** Properties */
    short colorUsage;
    short scanCount;
    short startScan;
    short yDib;
    short xDib;
    short height;
    short width;
    short yDest;
    short xDest;
    DIBitmap dib;

    /**
     * Creates a new (blank) instance of SetDIBToDev. The properties can then
     * be set via the read method or the property setters.
     */
    public SetDIBToDev() {
        this.colorUsage = 0;
        this.scanCount = 0;
        this.startScan = 0;
        this.yDib = 0;
        this.xDib = 0;
        this.height = 0;
        this.width = 0;
        this.yDest = 0;
        this.xDest = 0;
        this.dib = null;
    }

    /**
     * Creates a new instance of SetDIBToDev with all properties preset.
     *
     * @param colorUsage
     * @param scanCount
     * @param startScan
     * @param xDib
     * @param yDib
     * @param width
     * @param height
     * @param xDest
     * @param yDest
     * @param dib
     */
    public SetDIBToDev(short colorUsage, short scanCount, short startScan, short xDib, short yDib, short width, short height, short xDest, short yDest, DIBitmap dib) {
        this.colorUsage = colorUsage;
        this.scanCount = scanCount;
        this.startScan = startScan;
        this.xDib = xDib;
        this.yDib = yDib;
        this.width = width;
        this.height = height;
        this.xDest = xDest;
        this.yDest = yDest;
        this.dib = dib;
    }

    /**
     * Creates a new instance of SetDIBToDev and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public SetDIBToDev(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property colorUsage
     *
     * @param colorUsage (short) new value of property colorUsage
     */
    public void setColorUsage(short colorUsage) {
        this.colorUsage = colorUsage;
    }

    /**
     * Getter for property colorUsage
     *
     * @return the value of the property colorUsage (short)
     */
    public short getColorUsage() {
        return this.colorUsage;
    }

    /**
     * Setter for the property scanCount
     *
     * @param scanCount (short) new value of the property scanCount
     */
    public void setScanCount(short scanCount) {
        this.scanCount = scanCount;
    }

    /**
     * Getter for the property scanCount
     *
     * @return the value of the property scanCount (short)
     */
    public short getScanCount() {
        return this.scanCount;
    }

    /**
     * Setter for the property startScan
     *
     * @param startScan (short) new value of the property startScan
     */
    public void setStartScan(short startScan) {
        this.startScan = startScan;
    }

    /**
     * Getter for the property startScan
     *
     * @return the value of the property startScan (short)
     */
    public short getStartScan() {
        return this.startScan;
    }

    /**
     * Setter for the property xDib
     *
     * @param xDib (short) new value of the property xDib
     */
    public void setXDib(short xDib) {
        this.xDib = xDib;
    }

    /**
     * Getter for the property xDib
     *
     * @return the value of the property xDib (short)
     */
    public short getXDib() {
        return this.xDib;
    }

    /**
     * Setter for the property yDib
     *
     * @param yDib (short) new value of the property yDib
     */
    public void setYDib(short yDib) {
        this.yDib = yDib;
    }

    /**
     * Getter for the property yDib
     *
     * @return the value of the property yDib (short)
     */
    public short getYDib() {
        return this.yDib;
    }

    /**
     * Setter for the property width
     *
     * @param width (short) new value of the property width
     */
    public void setWidth(short width) {
        this.width = width;
    }

    /**
     * Getter for the property width
     *
     * @return the value of the property width (short)
     */
    public short getWidth() {
        return this.width;
    }

    /**
     * Setter for the property height
     *
     * @param height (short) new value of the property height
     */
    public void setHeight(short height) {
        this.height = height;
    }

    /**
     * Getter for the property height
     *
     * @return the value of the property height (short)
     */
    public short getHeight() {
        return this.height;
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
     * Writes the content of the SetDIBToDev record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETDIBTODEV);

        WMFConstants.writeLittleEndian(out, this.colorUsage);
        WMFConstants.writeLittleEndian(out, this.scanCount);
        WMFConstants.writeLittleEndian(out, this.startScan);
        WMFConstants.writeLittleEndian(out, this.yDib);
        WMFConstants.writeLittleEndian(out, this.xDib);
        WMFConstants.writeLittleEndian(out, this.height);
        WMFConstants.writeLittleEndian(out, this.width);
        WMFConstants.writeLittleEndian(out, this.yDest);
        WMFConstants.writeLittleEndian(out, this.xDest);
        this.dib.write(out);
    }

    /**
     * Reads the content of a SetDIBToDev record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        this.colorUsage = WMFConstants.readLittleEndianShort(in);
        this.scanCount = WMFConstants.readLittleEndianShort(in);
        this.startScan = WMFConstants.readLittleEndianShort(in);
        this.yDib = WMFConstants.readLittleEndianShort(in);
        this.xDib = WMFConstants.readLittleEndianShort(in);
        this.height = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        this.yDest = WMFConstants.readLittleEndianShort(in);
        this.xDest = WMFConstants.readLittleEndianShort(in);
        this.dib = new DIBitmap(in, this.colorUsage);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 12 + this.dib.getSize();
    }

    /**
     * Returns the content of the SetDIBToDev record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "SetDIBToDev:";
    }
}
