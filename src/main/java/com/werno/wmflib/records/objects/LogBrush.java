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
 * LogBrush.java
 *
 * Created on: 10-Mar-2010 19:44
 */

package com.werno.wmflib.records.objects;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the LogBrush object structure
 *
 * @author Peter Werno
 */
public class LogBrush implements RecordObject {
    /** Properties */
    short brushStyle;
    Color color;
    short brushHatch;

    /**
     * Creates a new (blank) instance of LogBrush. The properties can then be
     * filled via the read method or the property setters
     */
    public LogBrush() {
        this.brushStyle = 0;
        this.color = Color.BLACK;
        this.brushHatch = 0;
    }

    /**
     * Creates a new instance of LogBrush with all properties preset.
     *
     * @param brushStyle (short) the brush style (see definitions)
     * @param color (Color) the color
     * @param brushHatch (short) the brush hatch
     */
    public LogBrush(short brushStyle, Color color, short brushHatch) {
        this.brushStyle = brushStyle;
        this.color = color;
        this.brushHatch = brushHatch;
    }

    /**
     * Creates a new instance of LogBrush and reads all the properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public LogBrush(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property brushStyle
     *
     * @param brushStyle (short) new value of property brushStyle
     */
    public void setBrushStyle(short brushStyle) {
        this.brushStyle = brushStyle;
    }

    /**
     * Getter for property brushStyle
     *
     * @return the value of the property brushStyle (short)
     */
    public short getBrushStyle() {
        return this.brushStyle;
    }

    /**
     * Setter for property color
     *
     * @param color (Color) new value of property color
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Getter for property color
     *
     * @return the value of the property color (Color)
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * Setter for property brushHatch
     *
     * @param brushHatch (short) new value of property brushHatch
     */
    public void setBrushHatch(short brushHatch) {
        this.brushHatch = brushHatch;
    }

    /**
     * Getter for property brushHatch
     *
     * @return the value of the property brushHatch (short)
     */
    public short getBrushHatch() {
        return this.brushHatch;
    }

    /**
     * Writes the log brush to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, this.brushStyle);
        WMFConstants.writeColorRef(out, this.color);
        WMFConstants.writeLittleEndian(out, this.brushHatch);
    }

    /**
     * Reads the log brush from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        this.brushStyle = WMFConstants.readLittleEndianShort(in);
        this.color = WMFConstants.readLittleEndianColorRef(in);
        this.brushHatch = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 4;
    }
}
