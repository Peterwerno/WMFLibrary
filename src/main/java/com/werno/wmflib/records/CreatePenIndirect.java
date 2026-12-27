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
 * CreatePenIndirect.java
 * 
 * Created on: 21-Feb-2010 08:10
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.Pen;

/**
 * This class implements the record type "Create pen indirect"
 *
 * @author Peter Werno
 */
public class CreatePenIndirect extends ObjectRecord implements Record {
    /** Properties */
    private Pen pen;

    /**
     * Creates a new (blank) instance of CreatePenIndirec. The properties can
     * then be set via the read method or the property setters.
     */
    public CreatePenIndirect() {
        this.pen = new Pen(Pen.PENSTYLE_SOLID, (short)0, Color.BLACK);
    }

    /**
     * Creates a new instance of CreatePenIndirect
     *
     * @param penStyle (short) the pen style (see definitions above)
     * @param width (short) the pen width
     * @param color (Color) the pen color
     */
    public CreatePenIndirect(short penStyle, short width, Color color) {
        this.pen = new Pen(penStyle, width, color);
    }

    /**
     * Creates a new instance of CreatePenIndirect
     *
     * @param pen (Pen) the pen
     */
    public CreatePenIndirect(Pen pen) {
        this.pen = pen;
    }

    /**
     * Creates a new instance of CreatePenIndirect and reads all properties
     * from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public CreatePenIndirect(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property pen
     *
     * @param pen (Pen) new value of property pen
     */
    public void setPen(Pen pen) {
        this.pen = pen;
    }

    /**
     * Getter for property pen
     *
     * @return the value of the property pen
     */
    public Pen getPen() {
        return this.pen;
    }

    /**
     * Writes the record to a stream
     *
     * @param os (OutputStream) the strea
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_CREATEPENINDIRECT);
        this.pen.write(out);
    }

    /**
     * Reads the record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type have already been read
        this.pen = new Pen(in);
    }

    /**
     * Returns the size of this record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return 3 + this.pen.getSize();
    }

    /**
     * Returns the content of the createpenindirect record in a human readable
     * format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        return "CreatePenIndirect: (" + this.pen.toString() + ")";
    }
}
