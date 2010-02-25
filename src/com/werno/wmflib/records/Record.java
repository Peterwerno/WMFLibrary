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
 * Record.java
 *
 * Created on: 20-Feb-2010 22:28
 */

package com.werno.wmflib.records;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * This interface must be implemented by all record type classes
 *
 * @author Peter Werno
 */
public interface Record {
    /**
     * Write the record to a stream
     *
     * @param os (OutputStream) the stream
     * @throws IOException
     */
    public void write(OutputStream os) throws IOException;

    /**
     * Reads the record from a stream
     *
     * @param in (InputStream) the stream
     * @throws IOException
     */
    public void read(InputStream in) throws IOException;

    /**
     * Returns the size of the record
     *
     * @return the size (short)
     */
    public short getSize();

    /**
     * Returns if the record is an object type
     *
     * @return the object flag (boolean)
     */
    public boolean isObject();
}
