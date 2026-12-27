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
 * Placeable.java
 *
 * Created on 22-Feb-2010 20:49
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the new "placeable" meta header record. This can be
 * used instead (!!!) of the Header class and must be provided as the first
 * record.
 *
 * @author Peter Werno
 */
public class Placeable extends ShapeRecord implements Record {
    /** Definitions */
    public static final int PLACEABLE_KEY = 0x9AC6CDD7;

    /** Properties */
    private short x1;
    private short y1;
    private short x2;
    private short y2;
    private short twips;
    private short hwmf;

    /**
     * Creates a new (blank) instance of Placeable. The properties can then
     * either be set via the read-method or via the property setters.
     */
    public Placeable() {
        this.x1 = 0;
        this.y1 = 0;
        this.x2 = 0;
        this.y2 = 0;
        this.twips = 0;
        this.hwmf = 0;
    }

    /**
     * Creates a new instance of Placeable with preset width and height
     *
     * @param width (short) the width of the image
     * @param height (short) the height of the image
     */
    public Placeable(short width, short height) {
        this.x1 = 0;
        this.y1 = 0;
        this.x2 = width;
        this.y2 = height;
        this.twips = 1440;
        this.hwmf = 0;
    }

    /**
     * Creates a new instance of Placeable with the placement variables preset
     *
     * @param x1 (short) the x coordinate of the top left corner
     * @param y1 (short) the y coordinate of the top left corner
     * @param x2 (short) the x coordinate of the bottom right corner
     * @param y2 (short) the y coordinate of the bottom right corner
     */
    public Placeable(short x1, short y1, short x2, short y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.twips = 1440;
        this.hwmf = 0;
    }

    /**
     * Creates a new instance of Placeable with the placement and twips
     * variables preset
     *
     * @param x1 (short) the x coordinate of the top left corner
     * @param y1 (short) the y coordinate of the top left corner
     * @param x2 (short) the x coordinate of the bottom right corner
     * @param y2 (short) the y coordinate of the bottom right corner
     * @param twips (short) the points per inch
     */
    public Placeable(short x1, short y1, short x2, short y2, short twips) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.twips = twips;
        this.hwmf = 0;
    }

    /**
     * Creates a new instance of Placeable and reads all properties from a
     * stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Placeable(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property hwmf
     *
     * @param hwmf (short) new value of the property hwmf
     */
    public void setHwmf(short hwmf) {
        this.hwmf = hwmf;
    }

    /**
     * Getter for property hwmf
     *
     * @return the value of the property hwmf (short)
     */
    public short getHwmf() {
        return this.hwmf;
    }

    /**
     * Setter for property twips
     *
     * @param twips (short) new value of the property twips
     */
    public void setTwips(short twips) {
        this.twips = twips;
    }

    /**
     * Getter for property twips
     *
     * @return the value of the property twips (short)
     */
    public short getTwips() {
        return this.twips;
    }

    /**
     * Setter for property x1
     *
     * @param x1 (short) the value of the property x1
     */
    public void setX1(short x1) {
        this.x1 = x1;
    }

    /**
     * Getter for property x1
     *
     * @return the value of the property x1 (short)
     */
    public short getX1() {
        return this.x1;
    }

    /**
     * Setter for property y1
     *
     * @param y1 (short) the value of the property y1
     */
    public void setY1(short y1) {
        this.y1 = y1;
    }

    /**
     * Getter for property y1
     *
     * @return the value of the property y1 (short)
     */
    public short getY1() {
        return this.y1;
    }

    /**
     * Setter for property x2
     *
     * @param x2 (short) the value of the property x2
     */
    public void setX2(short x2) {
        this.x2 = x2;
    }

    /**
     * Getter for property x2
     *
     * @return the value of the property x2 (short)
     */
    public short getX2() {
        return this.x2;
    }

    /**
     * Setter for property y2
     *
     * @param y2 (short) the value of the property y2
     */
    public void setY2(short y2) {
        this.y2 = y2;
    }

    /**
     * Getter for property y2
     *
     * @return the value of the property y2 (short)
     */
    public short getY2() {
        return this.y2;
    }

    /**
     * Writes the placeable record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, PLACEABLE_KEY);
        // The MWmf handle must be 0
        WMFConstants.writeLittleEndian(out, hwmf);
        // Bounding box
        WMFConstants.writeLittleEndian(out, x1);
        WMFConstants.writeLittleEndian(out, y1);
        WMFConstants.writeLittleEndian(out, x2);
        WMFConstants.writeLittleEndian(out, y2);
        // Inch
        WMFConstants.writeLittleEndian(out, twips);
        // Reserved
        WMFConstants.writeLittleEndian(out, (int)0);

        short checksum = (short)0x9AC6;
        checksum += (short)0xCDD7;
        checksum += x1;
        checksum += y1;
        checksum += x2;
        checksum += y2;
        checksum += twips;

        WMFConstants.writeLittleEndian(out, checksum);
    }

    /**
     * Read in the record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Key and mwmf have alread been read
        // Read bounding box
        this.x1 = WMFConstants.readLittleEndianShort(in);
        this.y1 = WMFConstants.readLittleEndianShort(in);
        this.x2 = WMFConstants.readLittleEndianShort(in);
        this.y2 = WMFConstants.readLittleEndianShort(in);
        // Read INCH (twips)
        this.twips = WMFConstants.readLittleEndianShort(in);
        // 32bit reserved
        WMFConstants.readLittleEndianInt(in);
        short checksum = WMFConstants.readLittleEndianShort(in);
        // Forget about the checksum for now
    }

    /**
     * Returns the size of this record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 11;
    }

    /**
     * Returns the content of the placeable record in human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "Placeable (" + this.x1 + "," + this.y1 + ") - (" + this.x2 + "," + this.y2 + ") Twips: " + this.twips;
    }
}
