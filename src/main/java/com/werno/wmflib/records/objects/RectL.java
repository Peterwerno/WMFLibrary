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
 * RectL.java
 *
 * Created on: 08-Mar-2010 22:20
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Rect object structure
 *
 * @author Peter Werno
 */
public class RectL implements RecordObject {
    /** Properties */
    int left;
    int top;
    int right;
    int bottom;

    /**
     * Creates a new (blank) instance of RectL. The properties can then be
     * set via the read method or the property setters
     */
    public RectL() {
        this.left = 0;
        this.top = 0;
        this.right = 0;
        this.bottom = 0;
    }

    /**
     * Creates a new instance of RectL with all properties preset
     *
     * @param left (short) the x coordinate of the top left corner
     * @param top (short) the y coordinate of the top left corner
     * @param right (short) the x coordinate of the bottom right corner
     * @param bottom (short) the y coordinate of the bottom right corner
     */
    public RectL(int left, int top, int right, int bottom) {
        this.left = left;
        this.top = top;
        this.right = right;
        this.bottom = bottom;
    }

    /**
     * Creates a new instance of RectL and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public RectL(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property left
     *
     * @param left (int) new value of property left
     */
    public void setLeft(int left) {
        this.left = left;
    }

    /**
     * Getter for property left
     *
     * @return the value of the property left (int)
     */
    public int getLeft() {
        return this.left;
    }

    /**
     * Setter for property top
     *
     * @param top (int) new value of property top
     */
    public void setTop(int top) {
        this.top = top;
    }

    /**
     * Getter for property top
     *
     * @return the value of the property top (int)
     */
    public int getTop() {
        return this.top;
    }

    /**
     * Setter for property right
     *
     * @param right (int) new value of property right
     */
    public void setRight(int right) {
        this.right = right;
    }

    /**
     * Getter for property right
     *
     * @return the value of the property right (int)
     */
    public int getRight() {
        return this.right;
    }

    /**
     * Setter for property bottom
     *
     * @param bottom (int) new value of property bottom
     */
    public void setBottom(int bottom) {
        this.bottom = bottom;
    }

    /**
     * Getter for property bottom
     *
     * @return the value of the property bottom (int)
     */
    public int getBottom() {
        return this.bottom;
    }

    /**
     * Writes the Rect object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, left);
        WMFConstants.writeLittleEndian(out, top);
        WMFConstants.writeLittleEndian(out, right);
        WMFConstants.writeLittleEndian(out, bottom);
    }

    /**
     * Reads the Rect object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.left = WMFConstants.readLittleEndianInt(in);
        this.top = WMFConstants.readLittleEndianInt(in);
        this.right = WMFConstants.readLittleEndianInt(in);
        this.bottom = WMFConstants.readLittleEndianInt(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 8;
    }
}
