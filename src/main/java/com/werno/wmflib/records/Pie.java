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
 * Pie.java
 *
 * Created on: 24-Feb-2010 22:20
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class draws a pie on the WMF
 *
 * @author Peter Werno
 */
public class Pie extends ShapeRecord implements Record {
    /** The properties */
    short x1;
    short y1;
    short x2;
    short y2;
    short xRadial1;
    short yRadial1;
    short xRadial2;
    short yRadial2;

    /**
     * Creates a new (blank) instance of Pie. The properties can then be set
     * via the read method or via the property setters.
     */
    public Pie() {
        this.x1 = 0;
        this.y1 = 0;
        this.x2 = 0;
        this.y2 = 0;
        this.xRadial1 = 0;
        this.yRadial1 = 0;
        this.xRadial2 = 0;
        this.yRadial2 = 0;
    }

    /**
     * Creates a new instance of Pie with the main coordinates preset
     *
     * @param x1 (short) the x coordinate of the top left corner
     * @param y1 (short) the y coordinate of the top left corner
     * @param x2 (short) the x coordinate of the bottom right corner
     * @param y2 (short) the y coordinate of the bottom right corner
     */
    public Pie(short x1, short y1, short x2, short y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.xRadial1 = x1;
        this.yRadial1 = y1;
        this.xRadial2 = x2;
        this.yRadial2 = y2;
    }

    /**
     * Creates a new instance of Pie with the main coordinates preset
     *
     * @param x1 (short) the x coordinate of the top left corner
     * @param y1 (short) the y coordinate of the top left corner
     * @param x2 (short) the x coordinate of the bottom right corner
     * @param y2 (short) the y coordinate of the bottom right corner
     * @param xRadial1 (short) the x coordinate of radial 1
     * @param yRadial1 (short) the y coordinate of radial 1
     * @param xRadial2 (short) the x coordinate of radial 2
     * @param yRadial2 (short) the y coordinate of radial 2
     */
    public Pie(short x1, short y1, short x2, short y2, short xRadial1, short yRadial1, short xRadial2, short yRadial2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.xRadial1 = xRadial1;
        this.yRadial1 = yRadial1;
        this.xRadial2 = xRadial2;
        this.yRadial2 = yRadial2;
    }

    /**
     * Creates a new instance of Pie and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Pie(InputStream in) throws IOException {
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
     * Setter for the property xRadial1
     *
     * @param xRadial1 (short) new value of the property xRadial1
     */
    public void setXRadial1(short xRadial1) {
        this.xRadial1 = xRadial1;
    }

    /**
     * Getter for the property xRadial1
     *
     * @return the value of the property xRadial1 (short)
     */
    public short getXRadial1() {
        return this.xRadial1;
    }

    /**
     * Setter for the property yRadial1
     *
     * @param yRadial1 (short) new value of the property yRadial1
     */
    public void setYRadial1(short yRadial1) {
        this.yRadial1 = yRadial1;
    }

    /**
     * Getter for the property yRadial1
     *
     * @return the value of the property yRadial1 (short)
     */
    public short getYRadial1() {
        return this.yRadial1;
    }

    /**
     * Setter for the property xRadial2
     *
     * @param xRadial2 (short) new value of the property xRadial2
     */
    public void setXRadial2(short xRadial2) {
        this.xRadial2 = xRadial2;
    }

    /**
     * Getter for the property xRadial2
     *
     * @return the value of the property xRadial2 (short)
     */
    public short getXRadial2() {
        return this.xRadial2;
    }

    /**
     * Setter for the property yRadial2
     *
     * @param yRadial2 (short) new value of the property yRadial2
     */
    public void setYRadial2(short yRadial2) {
        this.yRadial2 = yRadial2;
    }

    /**
     * Getter for the property yRadial2
     *
     * @return the value of the property yRadial2 (short)
     */
    public short getYRadial2() {
        return this.yRadial2;
    }

    /**
     * Writes the content of the record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_PIE);
        WMFConstants.writeLittleEndian(out, yRadial2);
        WMFConstants.writeLittleEndian(out, xRadial2);
        WMFConstants.writeLittleEndian(out, yRadial1);
        WMFConstants.writeLittleEndian(out, xRadial1);
        WMFConstants.writeLittleEndian(out, y2);
        WMFConstants.writeLittleEndian(out, x2);
        WMFConstants.writeLittleEndian(out, y1);
        WMFConstants.writeLittleEndian(out, x1);
    }

    /**
     * Reads the record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type already read
        this.yRadial2 = WMFConstants.readLittleEndianShort(in);
        this.xRadial2 = WMFConstants.readLittleEndianShort(in);
        this.yRadial1 = WMFConstants.readLittleEndianShort(in);
        this.xRadial1 = WMFConstants.readLittleEndianShort(in);
        this.y2 = WMFConstants.readLittleEndianShort(in);
        this.x2 = WMFConstants.readLittleEndianShort(in);
        this.y1 = WMFConstants.readLittleEndianShort(in);
        this.x1 = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 11;
    }

    /**
     * Returns the content of the pie record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "Pie (" + this.x1 + "," + this.y1 + ") - (" + this.x2 + "," + this.y2 + "), radial1: (" + this.xRadial1 + "," + this.yRadial1 + "), radial2: (" + this.xRadial2 + "," + this.yRadial2 + ")";
    }
}
