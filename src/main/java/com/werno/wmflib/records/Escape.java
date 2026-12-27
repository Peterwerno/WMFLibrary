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
 * Escape.java
 *
 * Created on: 16-Mar-2010 20:56
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class implements the Escape record. This record is used when the other
 * record types don't fit. Unfortunately, the documentation on this feature is
 * rather sparse
 *
 * @author Peter Werno
 */
public class Escape extends ShapeRecord implements Record {
    /** Definitions for the escapeFunction property */
    public static final short ESCAPE_NEWFRAME = 0x0001;
    public static final short ESCAPE_ABORTDOC = 0x0002;
    public static final short ESCAPE_NEXTBAND = 0x0003;
    public static final short ESCAPE_SETCOLORTABLE = 0x0004;
    public static final short ESCAPE_GETCOLORTABLE = 0x0005;
    public static final short ESCAPE_FLUSHOUT = 0x0006;
    public static final short ESCAPE_DRAFTMODE = 0x0007;
    public static final short ESCAPE_QUERYESCSUPPORT = 0x0008;
    public static final short ESCAPE_SETABORTPROC = 0x0009;
    public static final short ESCAPE_STARTDOC = 0x000A;
    public static final short ESCAPE_ENDDOC = 0x000B;
    public static final short ESCAPE_GETPHYSPAGESIZE = 0x000C;
    public static final short ESCAPE_GETPRINTINGOFFSET = 0x000D;
    public static final short ESCAPE_GETSCALINGFACTOR = 0x000E;
    public static final short ESCAPE_META_ESCAPE_ENHANCED_METAFILE = 0x000F;
    public static final short ESCAPE_SETPENWIDTH = 0x0010;
    public static final short ESCAPE_SETCOPYCOUNT = 0x0011;
    public static final short ESCAPE_SETPAPERSOURCE = 0x0012;
    public static final short ESCAPE_PASSTHROUGH = 0x0013;
    public static final short ESCAPE_GETTECHNOLOGY = 0x0014;
    public static final short ESCAPE_SETLINECAP = 0x0015;
    public static final short ESCAPE_SETLINEJOIN = 0x0016;
    public static final short ESCAPE_SETMITERLIMIT = 0x0017;
    public static final short ESCAPE_BANDINFO = 0x0018;
    public static final short ESCAPE_DRAWPATTERNRECT = 0x0019;
    public static final short ESCAPE_GETVECTORPENSIZE = 0x001A;
    public static final short ESCAPE_GETVECTORBRUSHSIZE = 0x001B;
    public static final short ESCAPE_ENABLEDUPLEX = 0x001C;
    public static final short ESCAPE_GETSETPAPERBINS = 0x001D;
    public static final short ESCAPE_GETSETPRINTORIENT = 0x001E;
    public static final short ESCAPE_ENUMPAPERBINS = 0x001F;
    public static final short ESCAPE_SETDIBSCALING = 0x0020;
    public static final short ESCAPE_EPSPRINTING = 0x0021;
    public static final short ESCAPE_ENUMPAPERMETRICS = 0x0022;
    public static final short ESCAPE_GETSETPAPERMETRICS = 0x0023;
    public static final short ESCAPE_POSTSCRIPT_DATA = 0x0025;
    public static final short ESCAPE_POSTSCRIPT_IGNORE = 0x0026;
    public static final short ESCAPE_GETDEVICEUNITS = 0x002A;
    public static final short ESCAPE_GETEXTENDEDTEXTMETRICS = 0x0100;
    public static final short ESCAPE_GETPAIRKERNTABLE = 0x0102;
    public static final short ESCAPE_EXTTEXTOUT = 0x0200;
    public static final short ESCAPE_GETFACENAME = 0x0201;
    public static final short ESCAPE_DOWNLOADFACE = 0x0202;
    public static final short ESCAPE_METAFILE_DRIVER = 0x0801;
    public static final short ESCAPE_QUERYDIBSUPPORT = 0x0C01;
    public static final short ESCAPE_BEGIN_PATH = 0x1000;
    public static final short ESCAPE_CLIP_TO_PATH = 0x1001;
    public static final short ESCAPE_END_PATH = 0x1002;
    public static final short ESCAPE_OPEN_CHANNEL = 0x100E;
    public static final short ESCAPE_DOWNLOADHEADER = 0x100F;
    public static final short ESCAPE_CLOSE_CHANNEL = 0x1010;
    public static final short ESCAPE_POSTSCRIPT_PASSTHROUGH = 0x1013;
    public static final short ESCAPE_ENCAPSULATED_POSTSCRIPT = 0x1014;
    public static final short ESCAPE_POSTSCRIPT_IDENTIFY = 0x1015;
    public static final short ESCAPE_POSTSCRIPT_INJECTION = 0x1016;
    public static final short ESCAPE_CHECKJPEGFORMAT = 0x1017;
    public static final short ESCAPE_CHECKPNGFORMAT = 0x1018;
    public static final short ESCAPE_GET_PS_FEATURESETTING = 0x1019;
    public static final short ESCAPE_MXDC_ESCAPE = 0x101A;
    public static final short ESCAPE_SPCLPASSTHROUGH2 = 0x11D8;

    /** Properties */
    short escapeFunction;
    byte[] escapeData;

    /**
     * Creates a new (blank) instance of Escape. The properties can then be set
     * via the read method or the property setters.
     */
    public Escape() {
        this.escapeFunction = 0;
        this.escapeData = null;
    }

    /**
     * Creates a new instance of Escape with all properties preset.
     *
     * @param escapeFunction (short) the function number
     * @param escapeData (byte[]) the data
     */
    public Escape(short escapeFunction, byte[] escapeData) {
        this.escapeFunction = escapeFunction;
        this.escapeData = escapeData;
    }

    /**
     * Creates a new instance of Escape and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Escape(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property escapeFunction
     *
     * @param escapeFunction (short) new value of property escapeFunction
     */
    public void setEscapeFunction(short escapeFunction) {
        this.escapeFunction = escapeFunction;
    }

    /**
     * Getter for property escapeFunction
     *
     * @return the value of the property escapeFunction (short)
     */
    public short getEscapeFunction() {
        return this.escapeFunction;
    }

    /**
     * Setter for property escapeData
     *
     * @param escapeData (byte[]) new value of property escapeData
     */
    public void setEscapeData(byte[] escapeData) {
        this.escapeData = escapeData;
    }

    /**
     * Getter for property escapeData
     *
     * @return the value of the property escapeData (byte[])
     */
    public byte[] getEscapeData() {
        return this.escapeData;
    }

    /**
     * Writes the content of the Escape record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_ESCAPE);

        WMFConstants.writeLittleEndian(out, escapeFunction);
        WMFConstants.writeLittleEndian(out, (short)(escapeData.length));
        out.write(escapeData);
        if((escapeData.length % 2) == 1) out.write(0);
    }

    /**
     * Reads the content of an Escape record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // size and type have already been read
        this.escapeFunction = WMFConstants.readLittleEndianShort(in);
        int size = WMFConstants.readLittleEndianUnsignedShort(in);
        this.escapeData = WMFConstants.readBytes(in, size);
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 5 + (escapeData.length + 1) / 2;
    }

    /**
     * Returns the content of the Escape record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "Escape: " + this.escapeFunction;
    }
}
