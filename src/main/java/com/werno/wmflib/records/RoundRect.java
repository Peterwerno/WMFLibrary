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
 * RoundRect.java
 *
 * Created on: 24-Feb-2010 22:58
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class adds a rounded rectangle to the WMF
 *
 * @author Peter Werno
 */
public class RoundRect extends ShapeRecord implements Record {
    /** The properties */
    short x1;
    short y1;
    short x2;
    short y2;
    short width;
    short height;

    /**
     * Creates a new (blank) instance of RoundRect. The properties can then be
     * set via the read method or the property setters
     */
    public RoundRect() {
        this.x1 = 0;
        this.y1 = 0;
        this.x2 = 0;
        this.y2 = 0;
        this.width = 0;
        this.height = 0;
    }

    /**
     * Creates a new instance of RoundRect with all properties preset
     *
     * @param x1 (short) the x coordinate of the top left corner
     * @param y1 (short) the y coordinate of the top left corner
     * @param x2 (short) the x coordinate of the bottom right corner
     * @param y2 (short) the y coordinate of the bottom right corner
     * @param width (short) the width (the round radius)
     * @param height (short) the height (the round radius)
     */
    public RoundRect(short x1, short y1, short x2, short y2, short width, short height) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.width = width;
        this.height = height;
    }

    /**
     * Creates a new instance of RoundRect and reads all properties from a
     * stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public RoundRect(InputStream in) throws IOException {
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
     * Writes the roundrect record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_ROUNDRECT);
        WMFConstants.writeLittleEndian(out, height);
        WMFConstants.writeLittleEndian(out, width);
        WMFConstants.writeLittleEndian(out, y2);
        WMFConstants.writeLittleEndian(out, x2);
        WMFConstants.writeLittleEndian(out, y1);
        WMFConstants.writeLittleEndian(out, x1);
    }

    /**
     * Reads the roundrect record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // The size and type have already been read

        this.height = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        this.y2 = WMFConstants.readLittleEndianShort(in);
        this.x2 = WMFConstants.readLittleEndianShort(in);
        this.y1 = WMFConstants.readLittleEndianShort(in);
        this.x1 = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 9;
    }

    /**
     * Returns the content of the roundrect record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "RoundRect (" + this.x1 + "," + this.y1 + ") - (" + this.x2 + "," + this.y2 + ") width: " + this.width + ", height: " + this.height;
    }
}
