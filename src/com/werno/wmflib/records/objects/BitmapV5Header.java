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
 * BitmapV5Header.java
 *
 * Created on: 09-Mar-2010 20:33
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Bitmap - V5 - Header
 *
 * @author Peter Werno
 */
public class BitmapV5Header extends BitmapV4Header implements RecordObject {
    /** Properties */
    int intent;
    int profileData;
    int profileSize;

    /**
     * Creates a new (blank) instance of BitmapV5Header. The properties can then
     * be filled via the read method or the property setters
     */
    public BitmapV5Header() {
        super();
        this.intent = 0;
        this.profileData = 0;
        this.profileSize = 0;
    }

    /**
     * Creates a new instance of BitmapV5Header with all properties preset.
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
     * @param intent (int)
     * @param profileData (int)
     * @param profileSize (int)
     */
    public BitmapV5Header(int width, int height, short planes, short bitCount, int compression, int imageSize, int xPelsPerMeter, int yPelsPerMeter, int colorUsed, int colorImportant, int redMask, int greenMask, int blueMask, int alphaMask, int colorSpaceType, CIEXYZTriple endPoints, int gammaRed, int gammaGreen, int gammaBlue, int intent, int profileData, int profileSize) {
        super(width, height, planes, bitCount, compression, imageSize, xPelsPerMeter, yPelsPerMeter, colorUsed, colorImportant, redMask, greenMask, blueMask, alphaMask, colorSpaceType, endPoints, gammaRed, gammaGreen, gammaBlue);
        this.intent = intent;
        this.profileData = profileData;
        this.profileSize = profileSize;
    }

    /**
     * Creates a new instance of BitmapV5Header and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public BitmapV5Header(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property intent
     *
     * @param intent (int) new value of the property intent
     */
    public void setIntent(int intent) {
        this.intent = intent;
    }

    /**
     * Getter for property intent
     *
     * @return the value of the property intent (int)
     */
    public int getIntent() {
        return this.intent;
    }

    /**
     * Setter for property profileData
     *
     * @param profileData (int) new value of the property profileData
     */
    public void setProfileData(int profileData) {
        this.profileData = profileData;
    }

    /**
     * Getter for property profileData
     *
     * @return the value of the property profileData (int)
     */
    public int getProfileData() {
        return this.profileData;
    }

    /**
     * Setter for property profileSize
     *
     * @param profileSize (int) new value of the property profileSize
     */
    public void setProfileSize(int profileSize) {
        this.profileSize = profileSize;
    }

    /**
     * Getter for property profileSize
     *
     * @return the value of the property profileSize (int)
     */
    public int getProfileSize() {
        return this.profileSize;
    }

    /**
     * Writes the content of the BitmapV5Header to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        super.write(out);
        WMFConstants.writeLittleEndian(out, this.intent);
        WMFConstants.writeLittleEndian(out, this.profileData);
        WMFConstants.writeLittleEndian(out, this.profileSize);
        WMFConstants.writeLittleEndian(out, (int)0);
    }

    /**
     * Reads the data of a BitmapV5Header from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        super.read(in);
        this.intent = WMFConstants.readLittleEndianInt(in);
        this.profileData = WMFConstants.readLittleEndianInt(in);
        this.profileSize = WMFConstants.readLittleEndianInt(in);
        // Ignored:
        WMFConstants.readLittleEndianInt(in);
    }

    /**
     * Returns the size of the object
     *
     * @return the size (short)
     */
    @Override
    public short getSize() {
        return (short)(super.getSize() + 16);
    }
}
