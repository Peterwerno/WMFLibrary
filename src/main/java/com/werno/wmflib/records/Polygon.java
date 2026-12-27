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
 * Polygon.java
 *
 * Created on: 24-Feb-2010 22:31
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
public class Polygon extends PolyLine implements Record {
    /**
     * Creates a new (blank) instance of Polygon. The properties can then be set
     * via the read method or the property setters.
     */
    public Polygon() {
        super();
    }

    /**
     * Creates a new instance of Polygon with the properties preset
     *
     * @param points (PointS[]) the points
     */
    public Polygon(PointS[] points) {
        super(points);
    }

    /**
     * Creates a new instance of Polygon and reads all properties from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public Polygon(InputStream in) throws IOException {
        super(in);
    }

    /**
     * Writes the polygon record to a stream
     *
     * @param out (OutputStream) the stream
     * @throws IOException
     */
    @Override
    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_POLYGON);
        WMFConstants.writeLittleEndian(out, (short)points.length);
        for(int i=0; i<points.length; i++) {
            points[i].write(out);
        }
    }

    /**
     * Returns the content of the polygon record in a human readable format
     *
     * @return the content (String)
     */
    @Override
    public String toString() {
        StringBuilder retVal = new StringBuilder("Polygon, \r\n");

        for(int i=0; i<points.length; i++) {
            retVal.append("  ").append(points[i].toString()).append("\r\n");
        }

        return retVal.toString();
    }
}
