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
 * PolyPolygon.java
 *
 * Created on: 24-Feb-2010 22:50
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;
import com.werno.wmflib.records.objects.PointS;

/**
 * This class implements the poly polygon record
 *
 * @author Peter Werno
 */
public class PolyPolygon extends ShapeRecord implements Record {
    /** Properties */
    PointS[][] polygons;

    /**
     * Creates a new (blank) instance of PolyPolygon. The properties can then
     * be set via the read-method or the property-setters
     */
    public PolyPolygon() {
        this.polygons = null;
    }

    /**
     * Creates a new instance of PolyPolygon with the points preset.
     *
     * @param polygons (PointS[][]) the points
     */
    public PolyPolygon(PointS[][] polygons) {
        this.polygons = polygons;
    }

    /**
     * Creates a new instance of PolyPolygon and reads all properties from
     * a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public PolyPolygon(InputStream in) throws IOException {
        this.read(in);
    }

    /**
     * Setter for property polygons
     *
     * @param polygons (PointS[][]) new value of the property polygons
     */
    public void setPolygons(PointS[][] polygons) {
        this.polygons = polygons;
    }

    /**
     * Getter for property polygons
     *
     * @return the value of the property polygons (PointS[][])
     */
    public PointS[][] getPolygons() {
        return this.polygons;
    }

    /**
     * Writes the polypolygon record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_POLYPOLYGON);
        WMFConstants.writeLittleEndian(out, (short)polygons.length);
        for(int i=0;i<polygons.length;i++) {
            WMFConstants.writeLittleEndian(out, (short)polygons[i].length);
        }
        for(int i=0; i<polygons.length; i++) {
            for(int j=0; j<polygons[i].length; j++) {
                polygons[i][j].write(out);
            }
        }
    }

    /**
     * Reads the polypolygon record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        // size and type have already been read

        short len = WMFConstants.readLittleEndianShort(in);
        this.polygons = new PointS[len][];

        for(int i=0; i<len; i++) {
            short subLen = WMFConstants.readLittleEndianShort(in);

            this.polygons[i] = new PointS[subLen];
        }

        for(int i=0; i<len; i++) {
            for(int j=0; j<polygons[i].length; j++) {
                PointS point = new PointS();

                point.read(in);
                polygons[i][j] = point;
            }
        }
    }

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize() {
        int pointsCount = 0;

        for(int i=0; i<polygons.length; i++) {
            pointsCount += polygons[i].length;
        }

        return (short)(4 + polygons.length + pointsCount * 2);
    }

    /**
     * Returns the content of the polypolygon record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        StringBuffer retVal = new StringBuffer("PolyPolygon: \r\n");

        for(int i=0; i<polygons.length; i++) {
            retVal.append("  Polygon:\r\n");
            for(int j=0; j<polygons[i].length; j++) {
                retVal.append("    ").append(polygons[i][j].toString()).append("\r\n");
            }
        }

        return retVal.toString();
    }
}
