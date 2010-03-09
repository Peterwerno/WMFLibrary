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
 * Brush.java
 *
 * Created on: 26-Feb-2010 08:05
 */

package com.werno.wmflib.records.objects;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the brush object
 *
 * @author Peter Werno
 */
public class Brush implements RecordObject {
    /** Definitions for brushStyle */
    public static final short BRUSHSTYLE_SOLID = 0x0000;
    public static final short BRUSHSTYLE_NULL = 0x0001;
    public static final short BRUSHSTYLE_HATCHED = 0x0002;
    public static final short BRUSHSTYLE_PATTERN = 0x0003;
    public static final short BRUSHSTYLE_INDEXED = 0x0004;
    public static final short BRUSHSTYLE_DIBPATTERN = 0x0005;
    public static final short BRUSHSTYLE_DIBPATTERNBT = 0x0006;
    public static final short BRUSHSTYLE_PATTERN8X8 = 0x0007;
    public static final short BRUSHSTYLE_DIBPATTERN8X8 = 0x0008;
    public static final short BRUSHSTYLE_MONOPATTERN = 0x0009;

    /** Definitions for hatchStyle */
    public static final short HATCHSTYLE_HORIZONTAL = 0x0000;
    public static final short HATCHSTYLE_VERTICAL = 0x0001;
    public static final short HATCHSTYLE_FDIAGONAL = 0x0002;
    public static final short HATCHSTYLE_BDIAGONAL = 0x0003;
    public static final short HATCHSTYLE_CROSS = 0x0004;
    public static final short HATCHSTYLE_DIAGCROSS = 0x0005;

    /** Color usage definitions for brush style dibpatternbt */
    public static final int COLORUSAGE_DIB_RGB_COLORS = 0x0000;
    public static final int COLORUSAGE_DIB_PAL_COLORS = 0x0001;
    public static final int COLORUSAGE_DIB_PAL_INDICES = 0x0002;

    /** Properties */
    short brushStyle;
    Color color;
    int colorUsage;
    Bitmap16 bitmap16;
    DIBitmap dib;
    short hatchStyle;

    /**
     * Creates a new (blank) instance of Brush. The properties can then be set
     * via the read-method or the property setters.
     */
    public Brush() {
        this.brushStyle = 0;
        this.color = Color.BLACK;
        this.colorUsage = 0;
        this.bitmap16 = null;
        this.dib = null;
        this.hatchStyle = 0;
    }

    /**
     * Creates a new instance of Brush that uses a Bitmap16 object as pattern
     *
     * @param bitmap16 (Bitmap16) the brush pattern
     */
    public Brush(Bitmap16 bitmap16) {
        this.brushStyle = BRUSHSTYLE_PATTERN;
        this.color = null;
        this.colorUsage = 0;
        this.bitmap16 = bitmap16;
        this.dib = null;
        this.hatchStyle = 0;
    }

    /**
     * Creates a new instance of Brush and reads in the properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Brush(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Creates a new instance of Brush that uses a DIBitmap object as pattern
     *
     * @param colorUsage (int) the color usage flag
     * @param dib (DIBitmap) the brush pattern
     */
    public Brush(int colorUsage, DIBitmap dib) {
        this.brushStyle = BRUSHSTYLE_DIBPATTERNBT;
        this.color = null;
        this.colorUsage = colorUsage;
        this.bitmap16 = null;
        this.dib = dib;
        this.hatchStyle = 0;
    }

    /**
     * Creates a new instance of Brush of style "hatched"
     *
     * @param color (Color) the color
     * @param hatchStyle (short) the hatch style
     */
    public Brush(Color color, short hatchStyle) {
        this.brushStyle = BRUSHSTYLE_HATCHED;
        this.color = color;
        this.colorUsage = 0;
        this.bitmap16 = null;
        this.dib = null;
        this.hatchStyle = hatchStyle;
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
     * Setter for property colorUsage
     *
     * @param colorUsage (int) new value of property colorUsage
     */
    public void setColorUsage(int colorUsage) {
        this.colorUsage = colorUsage;
    }

    /**
     * Getter for property colorUsage
     *
     * @return the value of the property colorUsage (int)
     */
    public int getColorUsage() {
        return this.colorUsage;
    }

    /**
     * Setter for property bitmap16
     *
     * @param bitmap16 (Bitmap16) new value of property bitmap16
     */
    public void setBitmap16(Bitmap16 bitmap16) {
        this.bitmap16 = bitmap16;
    }

    /**
     * Getter for property bitmap16
     *
     * @return the value of the property bitmap16 (bitmap16)
     */
    public Bitmap16 getBitmap16() {
        return this.bitmap16;
    }

    /**
     * Setter for property dib
     *
     * @param dib (DIBitmap) new value of property dib
     */
    public void setDib(DIBitmap dib) {
        this.dib = dib;
    }

    /**
     * Getter for property dib
     *
     * @return the value of the property dib (DIBitmap)
     */
    public DIBitmap getDib() {
        return this.dib;
    }

    /**
     * Setter for property hatchStyle
     *
     * @param hatchStyle (short) new value of property hatchStyle
     */
    public void setHatchStyle(short hatchStyle) {
        this.hatchStyle = hatchStyle;
    }

    /**
     * Getter for property hatchStyle
     *
     * @return the value of the property hatchStyle (short)
     */
    public short getHatchStyle() {
        return this.hatchStyle;
    }

    /**
     * Writes the brush object to the stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        WMFConstants.writeLittleEndian(out, brushStyle);
        switch(brushStyle) {
            case BRUSHSTYLE_PATTERN:
                WMFConstants.writeLittleEndian(out, (int)0);
                bitmap16.write(out);
                break;

            case BRUSHSTYLE_DIBPATTERNBT:
                WMFConstants.writeLittleEndian(out, colorUsage);
                dib.write(out);
                break;

            default:
                // The color in r-g-b-zero order
                out.write(this.color.getRed());
                out.write(this.color.getGreen());
                out.write(this.color.getBlue());
                out.write(0);
                break;
        }
    }

    /**
     * Reads the brush object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        this.brushStyle = WMFConstants.readLittleEndianShort(in);
        switch (brushStyle) {
            case BRUSHSTYLE_PATTERN:
                // Read but ignore the color part
                this.color = null;
                this.colorUsage = 0;
                WMFConstants.readLittleEndianInt(in);
                this.bitmap16 = new Bitmap16(in);
                this.dib = null;
                this.hatchStyle = 0;
                break;

            case BRUSHSTYLE_DIBPATTERNBT:
                this.color = null;
                this.colorUsage = WMFConstants.readLittleEndianInt(in);
                this.bitmap16 = null;
                this.dib = new DIBitmap(in);
                this.hatchStyle = 0;
                break;

            default:
                // The color in r-g-b-zero order
                int r = in.read();
                int g = in.read();
                int b = in.read();
                in.read();
                this.color = new Color(r, g, b);
                this.colorUsage = 0;
                this.bitmap16 = null;
                this.dib = null;
                this.hatchStyle = WMFConstants.readLittleEndianShort(in);
                break;
        }
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    public short getSize() {
        switch (brushStyle) {
            case BRUSHSTYLE_PATTERN:
                return (short)(3 + bitmap16.getSize());

            case BRUSHSTYLE_DIBPATTERNBT:
                return (short)(3 + dib.getSize());

            default:
                return 4;
        }
    }
    
}
