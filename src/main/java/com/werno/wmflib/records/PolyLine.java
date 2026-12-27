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
 * PolyLine.java
 *
 * Created on: 24-Feb-2010 22:24
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.PointS;

/**
 * This class draws a polygon on the WMF
 *
 * @author Peter Werno
 */
public class PolyLine extends ShapeRecord implements Record {
    /** Properties */
    PointS[] points;

    /**
     * Creates a new (blank) instance of PolyLine. The properties can then be
     * set via the read method or the property setters.
     */
    public PolyLine() {
        this.points = null;
    }

    /**
     * Creates a new instance of PolyLine with the properties preset.
     *
     * @param points (PointS[]) the points
     */
    public PolyLine(PointS[] points) {
        this.points = points;
    }

    /**
     * Creates a new instance of PolyLine and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public PolyLine(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for the property points
     *
     * @param points (PointS[]) new value of the property points
     */
    public void setPoints(PointS[] points) {
        this.points = points;
    }

    /**
     * Getter for the property points
     *
     * @return the value of the property points (PointS[])
     */
    public PointS[] getPoints() {
        return this.points;
    }

    /**
     * Writes the polyline record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_POLYLINE);
        WMFConstants.writeLittleEndian(out, (short)points.length);
        for(int i=0; i<points.length; i++) points[i].write(out);
    }

    /**
     * Reads the polyline record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    @Override
    public void read(InputStream in) throws IOException {
        // Size and type already read
        int numberOfPoints = WMFConstants.readLittleEndianUnsignedShort(in);
        this.points = new PointS[numberOfPoints];

        for(int i=0; i<numberOfPoints; i++) {
            this.points[i] = new PointS(in);
        }
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    @Override
    public int getSize() {
        return points.length * 2 + 4;
    }

    /**
     * Returns the content of the polyline record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        StringBuilder retVal = new StringBuilder("PolyLine, \r\n");

        for(int i=0; i<points.length; i++) {
            retVal.append("  ").append(points[i].toString()).append("\r\n");
        }
        
        return retVal.toString();
    }
}
