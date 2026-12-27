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
 * Arc.java
 *
 * Created on: 23-Feb-2010 20:41
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the arc record which draws an arc into the WMF
 *
 * @author Peter Werno
 */
public class Arc extends ShapeRecord implements Record {
    /** Properties */
    short x1;
    short y1;
    short x2;
    short y2;
    short xStartArc;
    short yStartArc;
    short xEndArc;
    short yEndArc;

    /**
     * Creates a new (blank) instance of Arc. the properties can then be filled
     * either via the read or the property setter methods.
     */
    public Arc() {
        this.x1 = 0;
        this.y1 = 0;
        this.x2 = 0;
        this.y2 = 0;
        this.xStartArc = 0;
        this.yStartArc = 0;
        this.xEndArc = 0;
        this.yEndArc = 0;
    }

    /**
     * Creates a new instance of Arc with all properties preset
     *
     * @param x1 (short) the x coordinate of the top left corner
     * @param y1 (short) the y coordinate of the top left corner
     * @param x2 (short) the x coordinate of the bottom right corner
     * @param y2 (short) the y coordinate of the bottom right corner
     * @param xStartArc (short) the x coordinate of the Start Arc
     * @param yStartArc (short) the y coordinate of the Start Arc
     * @param xEndArc (short) the x coordinate of the End Arc
     * @param yEndArc (short) the y coordinate of the End Arc
     */
    public Arc(short x1, short y1, short x2, short y2, short xStartArc, short yStartArc, short xEndArc, short yEndArc) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.xStartArc = xStartArc;
        this.yStartArc = yStartArc;
        this.xEndArc = xEndArc;
        this.yEndArc = yEndArc;
    }

    /**
     * Creates a new instance of Arc and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Arc(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for the property x1
     *
     * @param x1 (short) new value of the property x1
     */
    public void setX1(short x1) {
        this.x1 = x1;
    }

    /**
     * Getter for the property x1
     *
     * @return the value of the property x1 (short)
     */
    public short getX1() {
        return this.x1;
    }

    /**
     * Setter for the property y1
     *
     * @param y1 (short) new value of the property y1
     */
    public void setY1(short y1) {
        this.y1 = y1;
    }

    /**
     * Getter for the property y1
     *
     * @return the value of the property y1 (short)
     */
    public short getY1() {
        return this.y1;
    }

    /**
     * Setter for the property x2
     *
     * @param x2 (short) new value of the property x2
     */
    public void setX2(short x2) {
        this.x2 = x2;
    }

    /**
     * Getter for the property x2
     *
     * @return the value of the property x2 (short)
     */
    public short getX2() {
        return this.x2;
    }

    /**
     * Setter for the property y2
     *
     * @param y2 (short) new value of the property y2
     */
    public void setY2(short y2) {
        this.y2 = y2;
    }

    /**
     * Getter for the property y2
     *
     * @return the value of the property y2 (short)
     */
    public short getY2() {
        return this.y2;
    }

    /**
     * Setter for the property xStartArc
     *
     * @param xStartArc (short) new value of the property xStartArc
     */
    public void setXStartArc(short xStartArc) {
        this.xStartArc = xStartArc;
    }

    /**
     * Getter for the property xStartArc
     *
     * @return the value of the property xStartArc (short)
     */
    public short getXStartArc() {
        return this.xStartArc;
    }

    /**
     * Setter for the property yStartArc
     *
     * @param yStartArc (short) new value of the property yStartArc
     */
    public void setYStartArc(short yStartArc) {
        this.yStartArc = yStartArc;
    }

    /**
     * Getter for the property yStartArc
     *
     * @return the value of the property yStartArc (short)
     */
    public short getYStartArc() {
        return this.yStartArc;
    }

    /**
     * Setter for the property xEndArc
     *
     * @param xEndArc (short) new value of the property xEndArc
     */
    public void setXEndArc(short xEndArc) {
        this.xEndArc = xEndArc;
    }

    /**
     * Getter for the property xEndArc
     *
     * @return the value of the property xEndArc (short)
     */
    public short getXEndArc() {
        return this.xEndArc;
    }

    /**
     * Setter for the property yEndArc
     *
     * @param yEndArc (short) new value of the property yEndArc
     */
    public void setYEndArc(short yEndArc) {
        this.yEndArc = yEndArc;
    }

    /**
     * Getter for the property yEndArc
     *
     * @return the value of the property yEndArc (short)
     */
    public short getYEndArc() {
        return this.yEndArc;
    }

    /**
     * Writes the record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_ARC);
        WMFConstants.writeLittleEndian(out, yEndArc);
        WMFConstants.writeLittleEndian(out, xEndArc);
        WMFConstants.writeLittleEndian(out, yStartArc);
        WMFConstants.writeLittleEndian(out, xStartArc);
        WMFConstants.writeLittleEndian(out, y2);
        WMFConstants.writeLittleEndian(out, x2);
        WMFConstants.writeLittleEndian(out, y1);
        WMFConstants.writeLittleEndian(out, x1);
    }

    /**
     * Reads the arc record from a stream
     * 
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read

        this.yEndArc = WMFConstants.readLittleEndianShort(in);
        this.xEndArc = WMFConstants.readLittleEndianShort(in);
        this.yStartArc = WMFConstants.readLittleEndianShort(in);
        this.xStartArc = WMFConstants.readLittleEndianShort(in);
        this.y2 = WMFConstants.readLittleEndianShort(in);
        this.x2 = WMFConstants.readLittleEndianShort(in);
        this.y1 = WMFConstants.readLittleEndianShort(in);
        this.x1 = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (11) (short)
     */
    @Override
    public int getSize() {
        return 11;
    }

    /**
     * Returns the content of the arc record in human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "Arc (" + this.x1 + "," + this.y1 + ") - (" + this.x2 + "," + this.y2 + ") StartArc (" + this.xStartArc + "," + this.yStartArc + ") EndArc (" + this.xEndArc + "," + this.yEndArc + ")";
    }
}
