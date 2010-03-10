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
 * ExtTextOut.java
 *
 * Created on: 24-Feb-2010 20:58
 */

package com.werno.wmflib.records;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

import com.werno.wmflib.WMFConstants;

/**
 * This class writes some text to the WMF
 *
 * @author Peter Werno
 */
public class ExtTextOut extends ShapeRecord implements Record{
    /** Definitions for the option flags */
    public static final short OPAQUE = 0x0002;
    public static final short CLIPPED = 0x0004;
    public static final short GLYPH_INDEX = 0x0010;
    public static final short RTLREADING = 0x0080;
    public static final short NUMERICSLOCAL = 0x0400;
    public static final short NUMERICSLATIN = 0x0800;
    public static final short PDY = 0x2000;

    /** Properties */
    short x;
    short y;
    String text;
    short options;
    short x1;
    short y1;
    short x2;
    short y2;
    short[] dx;

    /**
     * Creates a new (blank) instance of ExtTextOut. The properties can then be
     * set via the read-method or via the property setters.
     */
    public ExtTextOut() {
        this.x = 0;
        this.y = 0;
        this.text = "";
        this.options = 0;
        this.x1 = 0;
        this.y1 = 0;
        this.x2 = 0;
        this.y2 = 0;
        this.dx = null;
    }

    /**
     * Creates a new instance of ExtTextOut with position and text preset
     *
     * @param x (short) the x coordinate
     * @param y (short) the y coordinate
     * @param text (String) the text
     */
    public ExtTextOut(short x, short y, String text) {
        this.x = x;
        this.y = y;
        this.text = text;
        this.options = 0;
        this.x1 = x;
        this.y1 = y;
        this.x2 = x;
        this.y2 = y;
        this.dx = null;
    }

    /**
     * Creates a new instance of ExtTextOut and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public ExtTextOut(InputStream in) throws IOException {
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
     * Setter for the property text
     *
     * @param text (String) new value of the property text
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Getter for the property text
     *
     * @return the value of the property text (String)
     */
    public String getText() {
        return this.text;
    }

    /**
     * Setter for the property options
     *
     * @param options (short) new value of the property options
     */
    public void setOptions(short options) {
        this.options = options;
    }

    /**
     * Getter for the property options
     *
     * @return the value of the property options (short)
     */
    public short getOptions() {
        return this.options;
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
     * Setter for the property dx
     * 
     * @param dx (short[]) new value of the property dx
     */
    public void setDx(short[] dx) {
        this.dx = dx;
    }

    /**
     * Getter for the property dx
     *
     * @return the value of the property dx (short[])
     */
    public short[] getDx() {
        return this.dx;
    }

    /**
     * Writes the exttextout record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();
        int strLen = this.text.getBytes().length;

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_EXTTEXTOUT);
        WMFConstants.writeLittleEndian(out, y);
        WMFConstants.writeLittleEndian(out, x);
        WMFConstants.writeLittleEndian(out, (short)strLen);
        WMFConstants.writeLittleEndian(out, options);
        if((options & (OPAQUE | CLIPPED)) != 0) {
            WMFConstants.writeLittleEndian(out, x1);
            WMFConstants.writeLittleEndian(out, y1);
            WMFConstants.writeLittleEndian(out, x2);
            WMFConstants.writeLittleEndian(out, y2);
        }
        out.write(text.getBytes());
        if((strLen % 2) == 1) out.write(0);
        if(dx != null) {
            int max = dx.length;
            if(max > strLen) max = strLen;
            for(int i=0; i<max; i++) WMFConstants.writeLittleEndian(out, dx[i]);
            for(int i=max; i<strLen; i++) {
                out.write(0);
                out.write(0);
            }
        }
    }

    /**
     * Read the exttextout record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // size and type already read

        // y and x coordinate
        this.y = WMFConstants.readLittleEndianShort(in);
        this.x = WMFConstants.readLittleEndianShort(in);
        int strLen = WMFConstants.readLittleEndianShort(in);
        this.options = WMFConstants.readLittleEndianShort(in);
        if((this.options & (OPAQUE | CLIPPED)) != 0) {
            // read rectangle
            this.x1 = WMFConstants.readLittleEndianShort(in);
            this.y1 = WMFConstants.readLittleEndianShort(in);
            this.x2 = WMFConstants.readLittleEndianShort(in);
            this.y2 = WMFConstants.readLittleEndianShort(in);
        }
        // The string:
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        for(int i=0; i<strLen; i++) {
            baos.write(in.read());
        }

        this.text = new String(baos.toByteArray());

        // Read until the end the DX stuff
        ArrayList<Short> rdDx = new ArrayList<Short>();
        
        try {
            short dxVal = WMFConstants.readLittleEndianShort(in);
            rdDx.add(new Short(dxVal));
        }
        catch (IOException ioe) {
            
        }

        int size = rdDx.size();
        if(size > 0) {
            this.dx = new short[size];

            for(int i=0; i<size; i++)
                this.dx[i] = rdDx.get(i).shortValue();
        }
        else
            this.dx = null;
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize() {
        int strLen = text.getBytes().length;
        int dxLen = 0;
        int optRect = 0;

        if(dx != null) dxLen = dx.length;

        if((dxLen != 0) && (dxLen < strLen)) dxLen = strLen;
        if(dxLen > strLen) dxLen = strLen;
        if((options & (OPAQUE | CLIPPED)) != 0) optRect = 4;

        return (short)(7 + optRect + (strLen + 1) / 2 + dxLen);
    }

    /**
     * Returns the content of the exttextout record in human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "ExtTextOut (" + this.x + "," + this.y + ") \"" + this.text + "\"";
    }
}
