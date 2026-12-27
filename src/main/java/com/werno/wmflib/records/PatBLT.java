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
 * PatBLT.java
 *
 * Created on: 24-Feb-2010 21:44
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the pat blt record (whatever that does)
 *
 * @author Peter Werno
 */
public class PatBLT extends ShapeRecord implements Record {
    /** Definitions for the rasterOperation */
    public static final int RASTEROP_BLACKNESS = 0x00;
    public static final int RASTEROP_DPSOON = 0x01;
    public static final int RASTEROP_DPSONA = 0x02;
    public static final int RASTEROP_PSON = 0x03;
    public static final int RASTEROP_SDPONA = 0x04;
    public static final int RASTEROP_DPON = 0x05;
    public static final int RASTEROP_PDSXNON = 0x06;
    public static final int RASTEROP_PDSAON = 0x07;
    public static final int RASTEROP_SDPNAA = 0x08;
    public static final int RASTEROP_PDSXON = 0x09;
    public static final int RASTEROP_DPNA = 0x0A;
    public static final int RASTEROP_PSDNAON = 0x0B;
    public static final int RASTEROP_SPNA = 0x0C;
    public static final int RASTEROP_PDSNAON = 0x0D;
    public static final int RASTEROP_PDSONON = 0x0E;
    public static final int RASTEROP_PN = 0x0F;
    public static final int RASTEROP_PDSONA = 0x10;
    public static final int RASTEROP_NOTSRCERASE = 0x11;
    public static final int RASTEROP_SDPXNON = 0x12;
    public static final int RASTEROP_SDPAON = 0x13;
    public static final int RASTEROP_DPSXNON = 0x14;
    public static final int RASTEROP_DPSAON = 0x15;
    public static final int RASTEROP_PSDPSANAXX = 0x16;
    public static final int RASTEROP_SSPXDSXAXN = 0x17;
    public static final int RASTEROP_SPXPDXA = 0x18;
    public static final int RASTEROP_SDPSANAXN = 0x19;
    public static final int RASTEROP_PDSPAOX = 0x1A;
    public static final int RASTEROP_SDPSXAXN = 0x1B;
    public static final int RASTEROP_PSDPAOX = 0x1C;
    public static final int RASTEROP_DSPDXAXN = 0x1D;
    public static final int RASTEROP_PDSOX = 0x1E;
    public static final int RASTEROP_PDSOAN = 0x1F;
    public static final int RASTEROP_DPSNAA = 0x20;
    public static final int RASTEROP_SDPXON = 0x21;
    public static final int RASTEROP_DSNA = 0x22;
    public static final int RASTEROP_SPDNAON = 0x23;
    public static final int RASTEROP_SPXDSXA = 0x24;
    public static final int RASTEROP_PDSPANAXN = 0x25;
    public static final int RASTEROP_SDPSAOX = 0x26;
    public static final int RASTEROP_SDPSXNOX = 0x27;
    public static final int RASTEROP_DPSXA = 0x28;
    public static final int RASTEROP_PSDPSAOXXN = 0x29;
    public static final int RASTEROP_DPSANA = 0x2A;
    public static final int RASTEROP_SSPXPDXAXN = 0x2B;
    public static final int RASTEROP_SPDSOAX = 0x2C;
    public static final int RASTEROP_PSDNOX = 0x2D;
    public static final int RASTEROP_PSDPXOX = 0x2E;
    public static final int RASTEROP_PSDNOAN = 0x2F;
    public static final int RASTEROP_PSNA = 0x30;
    public static final int RASTEROP_SDPNAON = 0x31;
    public static final int RASTEROP_SDPSOOX = 0x32;
    public static final int RASTEROP_NOTSRCCOPY = 0x33;
    public static final int RASTEROP_SPDSAOX = 0x34;
    public static final int RASTEROP_SPDSXNOX = 0x35;
    public static final int RASTEROP_SDPOX = 0x36;
    public static final int RASTEROP_SDPOAN = 0x37;
    public static final int RASTEROP_PSDPOAX = 0x38;
    public static final int RASTEROP_SPDNOX = 0x39;
    public static final int RASTEROP_SPDSXOX = 0x3A;
    public static final int RASTEROP_SPDNOAN = 0x3B;
    public static final int RASTEROP_PSX = 0x3C;
    public static final int RASTEROP_SPDSONOX = 0x3D;
    public static final int RASTEROP_SPDSNAOX = 0x3E;
    public static final int RASTEROP_PSAN = 0x3F;
    public static final int RASTEROP_PSDNAA = 0x40;
    public static final int RASTEROP_DPSXON = 0x41;
    public static final int RASTEROP_SDXPDXA = 0x42;
    public static final int RASTEROP_SPDSANAXN = 0x43;
    public static final int RASTEROP_SRCERASE = 0x44;
    public static final int RASTEROP_DPSNAON = 0x45;
    public static final int RASTEROP_DSPDAOX = 0x46;
    public static final int RASTEROP_PSDPXAXN = 0x47;
    public static final int RASTEROP_SDPXA = 0x48;
    public static final int RASTEROP_PDSPDAOXXN = 0x49;
    public static final int RASTEROP_DPSDOAX = 0x4A;
    public static final int RASTEROP_PDSNOX = 0x4B;
    public static final int RASTEROP_SDPANA = 0x4C;
    public static final int RASTEROP_SSPXDSXOXN = 0x4D;
    public static final int RASTEROP_PDSPXOX = 0x4E;
    public static final int RASTEROP_PDSNOAN = 0x4F;
    public static final int RASTEROP_PDNA = 0x50;
    public static final int RASTEROP_DSPNAON = 0x51;
    public static final int RASTEROP_DPSDAOX = 0x52;
    public static final int RASTEROP_SPDSXAXN = 0x53;
    public static final int RASTEROP_DPSONON = 0x54;
    public static final int RASTEROP_DSTINVERT = 0x55;
    public static final int RASTEROP_DPSOX = 0x56;
    public static final int RASTEROP_DPSOAN = 0x57;
    public static final int RASTEROP_PDSPOAX = 0x58;
    public static final int RASTEROP_DPSNOX = 0x59;
    public static final int RASTEROP_PATINVERT = 0x5A;
    public static final int RASTEROP_DPSDONOX = 0x5B;
    public static final int RASTEROP_DPSDXOX = 0x5C;
    public static final int RASTEROP_DPSNOAN = 0x5D;
    public static final int RASTEROP_DPSDNAOX = 0x5E;
    public static final int RASTEROP_DPAN = 0x5F;
    public static final int RASTEROP_PDSXA = 0x60;
    public static final int RASTEROP_DSPDSAOXXN = 0x61;
    public static final int RASTEROP_DSPDOAX = 0x62;
    public static final int RASTEROP_SDPNOX = 0x63;
    public static final int RASTEROP_SDPSOAX = 0x64;
    public static final int RASTEROP_DSPNOX = 0x65;
    public static final int RASTEROP_SRCINVERT = 0x66;
    public static final int RASTEROP_SDPSONOX = 0x67;
    public static final int RASTEROP_DSPDSONOXXN = 0x68;
    public static final int RASTEROP_PDSXXN = 0x69;
    public static final int RASTEROP_DPSAX = 0x6A;
    public static final int RASTEROP_PSDPSOAXXN = 0x6B;
    public static final int RASTEROP_SDPAX = 0x6C;
    public static final int RASTEROP_PDSPDOAXXN = 0x6D;
    public static final int RASTEROP_SDPSNOAX = 0x6E;
    public static final int RASTEROP_PDXNAN = 0x6F;
    public static final int RASTEROP_PDSANA = 0x70;
    public static final int RASTEROP_SSDXPDXAXN = 0x71;
    public static final int RASTEROP_SDPSXOX = 0x72;
    public static final int RASTEROP_SDPNOAN = 0x73;
    public static final int RASTEROP_DSPDXOX = 0x74;
    public static final int RASTEROP_DSPNOAN = 0x75;
    public static final int RASTEROP_SDPSNAOX = 0x76;
    public static final int RASTEROP_DSAN = 0x77;
    public static final int RASTEROP_PDSAX = 0x78;
    public static final int RASTEROP_DSPDSOAXXN = 0x79;
    public static final int RASTEROP_DPSDNOAX = 0x7A;
    public static final int RASTEROP_SDPXNAN = 0x7B;
    public static final int RASTEROP_SPDSNOAX = 0x7C;
    public static final int RASTEROP_DPSXNAN = 0x7D;
    public static final int RASTEROP_SPXDSXO = 0x7E;
    public static final int RASTEROP_DPSAAN = 0x7F;
    public static final int RASTEROP_DPSAA = 0x80;
    public static final int RASTEROP_SPXDSXON = 0x81;
    public static final int RASTEROP_DPSXNA = 0x82;
    public static final int RASTEROP_SPDSNOAXN = 0x83;
    public static final int RASTEROP_SDPXNA = 0x84;
    public static final int RASTEROP_PDSPNOAXN = 0x85;
    public static final int RASTEROP_DSPDSOAXX = 0x86;
    public static final int RASTEROP_PDSAXN = 0x87;
    public static final int RASTEROP_SRCAND = 0x88;
    public static final int RASTEROP_SDPSNAOXN = 0x89;
    public static final int RASTEROP_DSPNOA = 0x8A;
    public static final int RASTEROP_DSPDXOXN = 0x8B;
    public static final int RASTEROP_SDPNOA = 0x8C;
    public static final int RASTEROP_SDPSXOXN = 0x8D;
    public static final int RASTEROP_SSDXPDXAX = 0x8E;
    public static final int RASTEROP_PDSANAN = 0x8F;
    public static final int RASTEROP_PDSXNA = 0x90;
    public static final int RASTEROP_SDPSNOAXN = 0x91;
    public static final int RASTEROP_DPSDPOAXX = 0x92;
    public static final int RASTEROP_SPDAXN = 0x93;
    public static final int RASTEROP_PSDPSOAXX = 0x94;
    public static final int RASTEROP_DPSAXN = 0x95;
    public static final int RASTEROP_DPSXX = 0x96;
    public static final int RASTEROP_PSDPSONOXX = 0x97;
    public static final int RASTEROP_SDPSONOXN = 0x98;
    public static final int RASTEROP_DSXN = 0x99;
    public static final int RASTEROP_DPSNAX = 0x9A;
    public static final int RASTEROP_SDPSOAXN = 0x9B;
    public static final int RASTEROP_SPDNAX = 0x9C;
    public static final int RASTEROP_DSPDOAXN = 0x9D;
    public static final int RASTEROP_DSPDSAOXX = 0x9E;
    public static final int RASTEROP_PDSXAN = 0x9F;
    public static final int RASTEROP_DPA = 0xA0;
    public static final int RASTEROP_PDSPNAOXN = 0xA1;
    public static final int RASTEROP_DPSNOA = 0xA2;
    public static final int RASTEROP_DPSDXOXN = 0xA3;
    public static final int RASTEROP_PDSPONOXN = 0xA4;
    public static final int RASTEROP_PDXN = 0xA5;
    public static final int RASTEROP_DSPNAX = 0xA6;
    public static final int RASTEROP_PDSPOAXN = 0xA7;
    public static final int RASTEROP_DPSOA = 0xA8;
    public static final int RASTEROP_DPSOXN = 0xA9;
    public static final int RASTEROP_D = 0xAA;
    public static final int RASTEROP_DPSONO = 0xAB;
    public static final int RASTEROP_SPDSXAX = 0xAC;
    public static final int RASTEROP_DPSDAOXN = 0xAD;
    public static final int RASTEROP_DSPNAO = 0xAE;
    public static final int RASTEROP_DPNO = 0xAF;
    public static final int RASTEROP_PDSNOA = 0xB0;
    public static final int RASTEROP_PDSPXOXN = 0xB1;
    public static final int RASTEROP_SSPXDSXOX = 0xB2;
    public static final int RASTEROP_SDPANAN = 0xB3;
    public static final int RASTEROP_PSDNAX = 0xB4;
    public static final int RASTEROP_DPSDOAXN = 0xB5;
    public static final int RASTEROP_DPSDPAOXX = 0xB6;
    public static final int RASTEROP_SDPXAN = 0xB7;
    public static final int RASTEROP_PSDPXAX = 0xB8;
    public static final int RASTEROP_DSPDAOXN = 0xB9;
    public static final int RASTEROP_DPSNAO = 0xBA;
    public static final int RASTEROP_MERGEPAINT = 0xBB;
    public static final int RASTEROP_SPDSANAX = 0xBC;
    public static final int RASTEROP_SDXPDXAN = 0xBD;
    public static final int RASTEROP_DPSXO = 0xBE;
    public static final int RASTEROP_DPSANO = 0xBF;
    public static final int RASTEROP_MERGECOPY = 0xC0;
    public static final int RASTEROP_SPDSNAOXN = 0xC1;
    public static final int RASTEROP_SPDSONOXN = 0xC2;
    public static final int RASTEROP_PSXN = 0xC3;
    public static final int RASTEROP_SPDNOA = 0xC4;
    public static final int RASTEROP_SPDSXOXN = 0xC5;
    public static final int RASTEROP_SDPNAX = 0xC6;
    public static final int RASTEROP_PSDPOAXN = 0xC7;
    public static final int RASTEROP_SDPOA = 0xC8;
    public static final int RASTEROP_SPDOXN = 0xC9;
    public static final int RASTEROP_DPSDXAX = 0xCA;
    public static final int RASTEROP_SPDSAOXN = 0xCB;
    public static final int RASTEROP_SRCCOPY = 0xCC;
    public static final int RASTEROP_SDPONO = 0xCD;
    public static final int RASTEROP_SDPNAO = 0xCE;
    public static final int RASTEROP_SPNO = 0xCF;
    public static final int RASTEROP_PSDNOA = 0xD0;
    public static final int RASTEROP_PSDPXOXN = 0xD1;
    public static final int RASTEROP_PDSNAX = 0xD2;
    public static final int RASTEROP_SPDSOAXN = 0xD3;
    public static final int RASTEROP_SSPXPDXAX = 0xD4;
    public static final int RASTEROP_DPSANAN = 0xD5;
    public static final int RASTEROP_PSDPSAOXX = 0xD6;
    public static final int RASTEROP_DPSXAN = 0xD7;
    public static final int RASTEROP_PDSPXAX = 0xD8;
    public static final int RASTEROP_SDPSAOXN = 0xD9;
    public static final int RASTEROP_DPSDANAX = 0xDA;
    public static final int RASTEROP_SPXDSXAN = 0xDB;
    public static final int RASTEROP_SPDNAO = 0xDC;
    public static final int RASTEROP_SDNO = 0xDD;
    public static final int RASTEROP_SDPXO = 0xDE;
    public static final int RASTEROP_SDPANO = 0xDF;
    public static final int RASTEROP_PDSOA = 0xE0;
    public static final int RASTEROP_PDSOXN = 0xE1;
    public static final int RASTEROP_DSPDXAX = 0xE2;
    public static final int RASTEROP_PSDPAOXN = 0xE3;
    public static final int RASTEROP_SDPSXAX = 0xE4;
    public static final int RASTEROP_PDSPAOXN = 0xE5;
    public static final int RASTEROP_SDPSANAX = 0xE6;
    public static final int RASTEROP_SPXPDXAN = 0xE7;
    public static final int RASTEROP_SSPXDSXAX = 0xE8;
    public static final int RASTEROP_DSPDSANAXXN = 0xE9;
    public static final int RASTEROP_DPSAO = 0xEA;
    public static final int RASTEROP_DPSXNO = 0xEB;
    public static final int RASTEROP_SDPAO = 0xEC;
    public static final int RASTEROP_SDPXNO = 0xED;
    public static final int RASTEROP_SRCPAINT = 0xEE;
    public static final int RASTEROP_SDPNOO = 0xEF;
    public static final int RASTEROP_PATCOPY = 0xF0;
    public static final int RASTEROP_PDSONO = 0xF1;
    public static final int RASTEROP_PDSNAO = 0xF2;
    public static final int RASTEROP_PSNO = 0xF3;
    public static final int RASTEROP_PSDNAO = 0xF4;
    public static final int RASTEROP_PDNO = 0xF5;
    public static final int RASTEROP_PDSXO = 0xF6;
    public static final int RASTEROP_PDSANO = 0xF7;
    public static final int RASTEROP_PDSAO = 0xF8;
    public static final int RASTEROP_PDSXNO = 0xF9;
    public static final int RASTEROP_DPO = 0xFA;
    public static final int RASTEROP_PATPAINT = 0xFB;
    public static final int RASTEROP_PSO = 0xFC;
    public static final int RASTEROP_PSDNOO = 0xFD;
    public static final int RASTEROP_DPSOO = 0xFE;
    public static final int RASTEROP_WHITENESS = 0xFF;

    /** Properties */
    short x;
    short y;
    short width;
    short height;
    int rasterOperation;

    /**
     * Creates a new (blank) instance of PatBLT. The properties can then be set
     * via the read-method or the property setters.
     */
    public PatBLT() {
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
        this.rasterOperation = 0;
    }

    /**
     * Creates a new instance of PatBLT with all properties preset.
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     * @param width (short) the width
     * @param height (short the height
     * @param rasterOperation (int) the raster operation
     */
    public PatBLT(short x, short y, short width, short height, int rasterOperation) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.rasterOperation = rasterOperation;
    }

    /**
     * Creates a new instance of PalBLT and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public PatBLT(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property x
     *
     * @param x (short) new value of the property x
     */
    public void setX(short x) {
        this.x = x;
    }

    /**
     * Getter for property x
     *
     * @return the value of the property x (short)
     */
    public short getX() {
        return this.x;
    }

    /**
     * Setter for property y
     *
     * @param y (short) new value of the property y
     */
    public void setY(short y) {
        this.y = y;
    }

    /**
     * Getter for property y
     *
     * @return the value of the property y (short)
     */
    public short getY() {
        return this.y;
    }

    /**
     * Setter for property width
     *
     * @param width (short) new value of the property width
     */
    public void setWidth(short width) {
        this.width = width;
    }

    /**
     * Getter for property width
     *
     * @return the value of the property width (short)
     */
    public short getWidth() {
        return this.width;
    }

    /**
     * Setter for property height
     *
     * @param height (short) new value of the property height
     */
    public void setHeight(short height) {
        this.height = height;
    }

    /**
     * Getter for property height
     *
     * @return the value of the property height (short)
     */
    public short getHeight() {
        return this.height;
    }

    /**
     * Setter for property rasterOperation
     *
     * @param rasterOperation (int) new value of the property rasterOperation
     */
    public void setRasterOperation(int rasterOperation) {
        this.rasterOperation = rasterOperation;
    }

    /**
     * Getter for property rasterOperation
     *
     * @return the value of the property rasterOperation (int)
     */
    public int getRasterOperation() {
        return this.rasterOperation;
    }

    /**
     * Writes the patblt record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_PATBLT);
        WMFConstants.writeLittleEndian(out, rasterOperation);
        WMFConstants.writeLittleEndian(out, height);
        WMFConstants.writeLittleEndian(out, width);
        WMFConstants.writeLittleEndian(out, y);
        WMFConstants.writeLittleEndian(out, x);
    }

    /**
     * Reads the patblt record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type already read
        this.rasterOperation = WMFConstants.readLittleEndianInt(in);
        this.height = WMFConstants.readLittleEndianShort(in);
        this.width = WMFConstants.readLittleEndianShort(in);
        this.y = WMFConstants.readLittleEndianShort(in);
        this.x = WMFConstants.readLittleEndianShort(in);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 9;
    }

    /**
     * Returns the content of the patblt record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "PatBLT (" + this.x + "," + this.y + ") width: " + this.width + ", height: " + this.height + ", rasterOp: " + this.rasterOperation;
    }
}
