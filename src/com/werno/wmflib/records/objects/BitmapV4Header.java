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
 * BitmapV4Header.java
 *
 * Created on: 09-Mar-2010 18:48
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the V4 header for bitmaps
 *
 * @author Peter Werno
 */
public class BitmapV4Header extends BitmapInfoHeader implements RecordObject {
    /** Definitions for the colorSpaceType property */
    public static final int COLORSPACE_CALIBRATED_RGB = 0x00000000;
    public static final int COLORSPACE_SRGB = 0x73524742;
    public static final int COLORSPACE_WINDOWS_COLOR_SPACE = 0x57696E20;
    
    /** Properties */
    int redMask;
    int greenMask;
    int blueMask;
    int alphaMask;
    int colorSpaceType;
    CIEXYZTriple endPoints;
    int gammaRed;
    int gammaGreen;
    int gammaBlue;

    /**
     * Creates a new (blank) instance of BitmapV4Header. The properties can then
     * be filled via the read method or the property setters
     */
    public BitmapV4Header() {
        super();
        this.redMask = 0;
        this.greenMask = 0;
        this.blueMask = 0;
        this.alphaMask = 0;
        this.colorSpaceType = 0;
        this.endPoints = null;
        this.gammaRed = 0;
        this.gammaGreen = 0;
        this.gammaBlue = 0;
    }

    /**
     * Creates a new instance of BitmapV4Header with all properties preset
     *
     * @param width (int) the width
     * @param height (int) the height
     * @param planes (short) the number of planes
     * @param bitCount (short) the bitCount value
     * @param compression (int) the compression id
     * @param imageSize (int) the image size
     * @param xPelsPerMeter (int) ??
     * @param yPelsPerMeter (int) ??
     * @param colorUsed (int) the color used index value
     * @param colorImportant (int) the color important index value
     * @param redMask (int) the red mask
     * @param greenMask (int) the green mask
     * @param blueMask (int) the blue mask
     * @param alphaMask (int) the alpha mask
     * @param colorSpaceType (int) the color space type
     * @param endPoints (CIEXYZTriple)
     * @param gammaRed (int)
     * @param gammaGreen (int)
     * @param gammaBlue (int)
     */
    public BitmapV4Header(int width, int height, short planes, short bitCount, int compression, int imageSize, int xPelsPerMeter, int yPelsPerMeter, int colorUsed, int colorImportant, int redMask, int greenMask, int blueMask, int alphaMask, int colorSpaceType, CIEXYZTriple endPoints, int gammaRed, int gammaGreen, int gammaBlue) {
        super(width, height, planes, bitCount, compression, imageSize, xPelsPerMeter, yPelsPerMeter, colorUsed, colorImportant);
        this.redMask = redMask;
        this.greenMask = greenMask;
        this.blueMask = blueMask;
        this.alphaMask = alphaMask;
        this.colorSpaceType = colorSpaceType;
        this.endPoints = endPoints;
        this.gammaRed = gammaRed;
        this.gammaGreen = gammaGreen;
        this.gammaBlue = gammaBlue;
    }

    /**
     * Creates a new instance of BitmapV4Header and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public BitmapV4Header(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property redMask
     *
     * @param redMask (int) new value of the property redMask
     */
    public void setRedMask(int redMask) {
        this.redMask = redMask;
    }

    /**
     * Getter for property redMask
     *
     * @return the value of the property redMask (int)
     */
    public int getRedMask() {
        return this.redMask;
    }

    /**
     * Setter for property greenMask
     *
     * @param greenMask (int) new value of the property greenMask
     */
    public void setGreenMask(int greenMask) {
        this.greenMask = greenMask;
    }

    /**
     * Getter for property greenMask
     *
     * @return the value of the property greenMask (int)
     */
    public int getGreenMask() {
        return this.greenMask;
    }

    /**
     * Setter for property blueMask
     *
     * @param blueMask (int) new value of the property blueMask
     */
    public void setBlueMask(int blueMask) {
        this.blueMask = blueMask;
    }

    /**
     * Getter for property blueMask
     *
     * @return the value of the property blueMask (int)
     */
    public int getBlueMask() {
        return this.blueMask;
    }

    /**
     * Setter for property alphaMask
     *
     * @param alphaMask (int) new value of the property alphaMask
     */
    public void setAlphaMask(int alphaMask) {
        this.alphaMask = alphaMask;
    }

    /**
     * Getter for property alphaMask
     *
     * @return the value of the property alphaMask (int)
     */
    public int getAlphaMask() {
        return this.alphaMask;
    }

    /**
     * Setter for property colorSpaceType
     *
     * @param colorSpaceType (int) new value of the property colorSpaceType
     */
    public void setColorSpaceType(int colorSpaceType) {
        this.colorSpaceType = colorSpaceType;
    }

    /**
     * Getter for property colorSpaceType
     *
     * @return the value of the property colorSpaceType (int)
     */
    public int getColorSpaceType() {
        return this.colorSpaceType;
    }

    /**
     * Setter for property endPoints
     *
     * @param endPoints (CIEXYZTriple) new value of property endPoints
     */
    public void setEndPoints(CIEXYZTriple endPoints) {
        this.endPoints = endPoints;
    }

    /**
     * Getter for property endPoints
     *
     * @return the value of the property endPoints (CIEXYZTriple)
     */
    public CIEXYZTriple getEndPoints() {
        return this.endPoints;
    }

    /**
     * Setter for property redMask
     *
     * @param redMask (int) new value of the property redMask
     */
    public void setGammaRed(int gammaRed) {
        this.gammaRed = gammaRed;
    }

    /**
     * Getter for property gammaRed
     *
     * @return the value of the property gammaRed (int)
     */
    public int getGammaRed() {
        return this.gammaRed;
    }

    /**
     * Setter for property gammaGreen
     *
     * @param gammaGreen (int) new value of the property gammaGreen
     */
    public void setGammaGreen(int gammaGreen) {
        this.gammaGreen = gammaGreen;
    }

    /**
     * Getter for property gammaGreen
     *
     * @return the value of the property gammaGreen (int)
     */
    public int getGammaGreen() {
        return this.gammaGreen;
    }

    /**
     * Setter for property gammaBlue
     *
     * @param gammaBlue (int) new value of the property gammaBlue
     */
    public void setGammaBlue(int gammaBlue) {
        this.gammaBlue = gammaBlue;
    }

    /**
     * Getter for property gammaBlue
     *
     * @return the value of the property gammaBlue (int)
     */
    public int getGammaBlue() {
        return this.gammaBlue;
    }

    /**
     * Writes the content of the BitmapV4Header to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        super.write(out);
        WMFConstants.writeLittleEndian(out, this.redMask);
        WMFConstants.writeLittleEndian(out, this.greenMask);
        WMFConstants.writeLittleEndian(out, this.blueMask);
        WMFConstants.writeLittleEndian(out, this.alphaMask);
        WMFConstants.writeLittleEndian(out, this.colorSpaceType);
        this.endPoints.write(out);
        WMFConstants.writeLittleEndian(out, this.gammaRed);
        WMFConstants.writeLittleEndian(out, this.gammaGreen);
        WMFConstants.writeLittleEndian(out, this.gammaBlue);
    }

    /**
     * Reads the content of a BitmapV4Header object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        super.read(in);
        this.redMask = WMFConstants.readLittleEndianInt(in);
        this.greenMask = WMFConstants.readLittleEndianInt(in);
        this.blueMask = WMFConstants.readLittleEndianInt(in);
        this.alphaMask = WMFConstants.readLittleEndianInt(in);
        this.colorSpaceType = WMFConstants.readLittleEndianInt(in);
        this.endPoints = new CIEXYZTriple(in);
        this.gammaRed = WMFConstants.readLittleEndianInt(in);
        this.gammaGreen = WMFConstants.readLittleEndianInt(in);
        this.gammaBlue = WMFConstants.readLittleEndianInt(in);
    }

    /**
     * Returns the size of the object
     * 
     * @return the size (short)
     */
    @Override
    public short getSize() {
        return (short)(super.getSize() + 68);
    }

}
