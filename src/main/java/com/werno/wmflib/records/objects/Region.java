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
 * Region.java
 *
 * Created on: 08-Mar-2010 22:12
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Region object structure
 *
 * @author Peter Werno
 */
public class Region implements RecordObject {
    /** Properties */
    short nextInChain;
    short objectType;
    int objectCount;
    short regionSize;
    short scanCount;
    short maxScan;
    Rect boundingRectangle;
    Scan[] scans;

    /**
     * Creates a new (blank) instance of Region. The properties can then be
     * filled using the read method or the property setters
     */
    public Region() {
        this.nextInChain = 0;
        this.objectType = 0;
        this.objectCount = 0;
        this.regionSize = 0;
        this.scanCount = 0;
        this.maxScan = 0;
        this.boundingRectangle = null;
        this.scans = null;
    }

    /**
     * Creates a new instance of Region with (almost) all properties preset
     * (some parameters are preset to required values)
     *
     * @param nextInChain (short) this will be ignored
     * @param objectType (short) the object type
     * @param objectCount (int) the object count
     * @param regionSize (short) the region size
     * @param scanCount (short) the scan count
     * @param maxScan (short) the max Scan
     * @param boundingRectangle (Rect) the bounding rectangle
     * @param scans (Scan[]) the scan lines
     */
    public Region(int objectCount, short regionSize, short scanCount, short maxScan, Rect boundingRectangle, Scan[] scans) {
        this.nextInChain = 0;
        this.objectType = 0x0006;
        this.objectCount = objectCount;
        this.regionSize = regionSize;
        this.scanCount = scanCount;
        this.maxScan = maxScan;
        this.boundingRectangle = boundingRectangle;
        this.scans = scans;
    }

    /**
     * Creates a new instance of Region with all properties preset
     *
     * @param nextInChain (short) this will be ignored
     * @param objectType (short) the object type
     * @param objectCount (int) the object count
     * @param regionSize (short) the region size
     * @param scanCount (short) the scan count
     * @param maxScan (short) the max Scan
     * @param boundingRectangle (Rect) the bounding rectangle
     * @param scans (Scan[]) the scan lines
     */
    public Region(short nextInChain, short objectType, int objectCount, short regionSize, short scanCount, short maxScan, Rect boundingRectangle, Scan[] scans) {
        this.nextInChain = nextInChain;
        this.objectType = objectType;
        this.objectCount = objectCount;
        this.regionSize = regionSize;
        this.scanCount = scanCount;
        this.maxScan = maxScan;
        this.boundingRectangle = boundingRectangle;
        this.scans = scans;
    }

    /**
     * Creates a new instance of Region and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Region(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property nextInChain
     *
     * @param nextInChain (short) new value of the property nextInChain
     */
    public void setNextInChain(short nextInChain) {
        this.nextInChain = nextInChain;
    }

    /**
     * Getter for property nextInChain
     *
     * @return the value of the property nextInChain (short)
     */
    public short getNextInChain() {
        return this.nextInChain;
    }

    /**
     * Setter for property objectType
     *
     * @param objectType (short) new value of the property objectType
     */
    public void setObjectType(short objectType) {
        this.objectType = objectType;
    }

    /**
     * Getter for property objectType
     *
     * @return the value of the property objectType (short)
     */
    public short getObjectType() {
        return this.objectType;
    }

    /**
     * Setter for property objectCount
     *
     * @param objectCount (int) new value of the property objectCount
     */
    public void setObjectCount(int objectCount) {
        this.objectCount = objectCount;
    }

    /**
     * Getter for property objectCount
     *
     * @return the value of the property objectCount (int)
     */
    public int getObjectCount() {
        return this.objectCount;
    }

    /**
     * Setter for property regionSize
     *
     * @param regionSize (short) new value of the property regionSize
     */
    public void setRegionSize(short regionSize) {
        this.regionSize = regionSize;
    }

    /**
     * Getter for property regionSize
     *
     * @return the value of the property regionSize (short)
     */
    public short getRegionSize() {
        return this.regionSize;
    }

    /**
     * Setter for property scanCount
     *
     * @param scanCount (short) new value of the property scanCount
     */
    public void setScanCount(short scanCount) {
        this.scanCount = scanCount;
    }

    /**
     * Getter for property scanCount
     *
     * @return the value of the property scanCount (short)
     */
    public short getScanCount() {
        return this.scanCount;
    }

    /**
     * Setter for property maxScan
     *
     * @param maxScan (short) new value of the property maxScan
     */
    public void setMaxScan(short maxScan) {
        this.maxScan = maxScan;
    }

    /**
     * Getter for property maxScan
     *
     * @return the value of the property maxScan (short)
     */
    public short getMaxScan() {
        return this.maxScan;
    }

    /**
     * Setter for property boundingRectangle
     *
     * @param boundingRectangle (Rect) new value of the property boundingRectangle
     */
    public void setBoundingRectangle(Rect boundingRectangle) {
        this.boundingRectangle = boundingRectangle;
    }

    /**
     * Getter for property boundingRectangle
     *
     * @return the value of the property boundingRectangle (Rect)
     */
    public Rect getBoundingRectangle() {
        return this.boundingRectangle;
    }

    /**
     * Setter for property scans
     *
     * @param scans (Scan[]) new value of the property scans
     */
    public void setScans(Scan[] scans) {
        this.scans = scans;
    }

    /**
     * Getter for property scans
     *
     * @return the value of the property scans (Scan[])
     */
    public Scan[] getScans() {
        return this.scans;
    }

    /**
     * Writes the region to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, this.nextInChain);
        WMFConstants.writeLittleEndian(out, this.objectType);
        WMFConstants.writeLittleEndian(out, this.objectCount);
        WMFConstants.writeLittleEndian(out, this.regionSize);
        WMFConstants.writeLittleEndian(out, this.scanCount);
        WMFConstants.writeLittleEndian(out, this.maxScan);
        this.boundingRectangle.write(out);
        for(int i=0; i<scans.length; i++) {
            this.scans[i].write(out);
        }
    }

    /**
     * Reads the region from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.nextInChain = WMFConstants.readLittleEndianShort(in);
        this.objectType = WMFConstants.readLittleEndianShort(in);
        this.objectCount = WMFConstants.readLittleEndianInt(in);
        this.regionSize = WMFConstants.readLittleEndianShort(in);
        this.scanCount = WMFConstants.readLittleEndianShort(in);
        this.maxScan = WMFConstants.readLittleEndianShort(in);
        this.boundingRectangle = new Rect();
        this.boundingRectangle.read(in);
        this.scans = new Scan[scanCount];
        for(int i=0; i<scans.length; i++)
            scans[i] = new Scan(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        int retVal = 11;

        for(int i=0; i<scans.length; i++) {
            retVal += scans[i].getSize();
        }

        return retVal;
    }
}
