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
 * LogColorSpaceW.java
 *
 * Created on: 10-Mar-2010 20:14
 */

package com.werno.wmflib.records.objects;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the log color space object
 *
 * @author Peter Werno
 */
public class LogColorSpaceW implements RecordObject {
    /** Properties */
    int colorSpaceType;
    int intent;
    CIEXYZTriple endPoints;
    int gammaRed;
    int gammaGreen;
    int gammaBlue;
    String fileName;

    /**
     * Creates a new (blank) instance of LogColorSpace. The properties can then
     * be filled via the read method or the property setters.
     */
    public LogColorSpaceW() {
        this.colorSpaceType = 0;
        this.intent = 0;
        this.endPoints = null;
        this.gammaRed = 0;
        this.gammaGreen = 0;
        this.gammaBlue = 0;
        this.fileName = "";
    }

    /**
     * Creates a new instance of LogColorSpace with all properties preset
     *
     * @param colorSpaceType
     * @param intent
     * @param endPoints
     * @param gammaRed
     * @param gammaGreen
     * @param gammaBlue
     * @param fileName
     */
    public LogColorSpaceW(int colorSpaceType, int intent, CIEXYZTriple endPoints, int gammaRed, int gammaGreen, int gammaBlue, String fileName) {
        this.colorSpaceType = colorSpaceType;
        this.intent = intent;
        this.endPoints = endPoints;
        this.gammaRed = gammaRed;
        this.gammaGreen = gammaGreen;
        this.gammaBlue = gammaBlue;
        this.fileName = fileName;
    }

    /**
     * Creates a new instance of LogColorSpace and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public LogColorSpaceW(InputStream in) throws IOException {
        this.read(in);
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
     * Setter for property fileName
     *
     * @param fileName (String) new value of property fileName
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Getter for property fileName
     *
     * @return the value of the property fileName (String)
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * Writes the logcolorspace object to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        // Signature and version are required
        WMFConstants.writeLittleEndian(out, 0x50534F43);
        WMFConstants.writeLittleEndian(out, 0x00000400);

        int size = this.getSize() * 2;
        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, this.colorSpaceType);
        WMFConstants.writeLittleEndian(out, this.intent);

        this.endPoints.write(out);

        WMFConstants.writeLittleEndian(out, this.gammaRed);
        WMFConstants.writeLittleEndian(out, this.gammaGreen);
        WMFConstants.writeLittleEndian(out, this.gammaBlue);

        if((fileName != null) && !fileName.equals("")) {
            int len = this.fileName.length();
            for(int i=0; i<len; i++) {
                char c = this.fileName.charAt(i);

                WMFConstants.writeLittleEndian(out, (short)c);
            }
        }
    }

    /**
     * Reads a log color space object from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // read signature and version and ignore them
        WMFConstants.readLittleEndianInt(in);
        WMFConstants.readLittleEndianInt(in);

        int size = WMFConstants.readLittleEndianInt(in);
        this.colorSpaceType = WMFConstants.readLittleEndianInt(in);
        this.intent = WMFConstants.readLittleEndianInt(in);

        this.endPoints = new CIEXYZTriple(in);

        this.gammaRed = WMFConstants.readLittleEndianInt(in);
        this.gammaGreen = WMFConstants.readLittleEndianInt(in);
        this.gammaBlue = WMFConstants.readLittleEndianInt(in);

        int fnLen = (size - 68) / 2;
        if(fnLen > 0) {
            char[] content = new char[fnLen];
            for(int i=0; i<fnLen; i++)
                content[i] = (char)WMFConstants.readLittleEndianShort(in);

            this.fileName = new String(content);
        }
        else
            this.fileName = "";
    }

    /**
     * Returns the size of the object
     *
     * @return ths size (short)
     */
    @Override
    public int getSize() {
        int fnLen = 0;
        if(this.fileName != null) fnLen = this.fileName.length();

        return 34 + fnLen;
    }
}
