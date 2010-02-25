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
 * SetTextColor.java
 *
 * Created on: 25-Feb-2010 21:05
 */

package com.werno.wmflib.records;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.werno.wmflib.WMFConstants;

/**
 * This class is used to change the color of text
 *
 * @author Peter Werno
 */
public class SetTextColor extends ShapeRecord implements Record {
    /** Properties */
    Color color;

    public SetTextColor() {
        this.color = Color.BLACK;
    }

    public SetTextColor(Color color) {
        this.color = color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return this.color;
    }

    public void write(OutputStream out) throws IOException {
        int size = this.getSize();

        WMFConstants.writeLittleEndian(out, size);
        WMFConstants.writeLittleEndian(out, WMFConstants.WMF_RECORD_SETTEXTCOLOR);
        out.write(this.color.getRed());
        out.write(this.color.getGreen());
        out.write(this.color.getBlue());
        out.write(0);
    }

    public void read(InputStream in) throws IOException {
        // size and type have already been read

        int r = in.read();
        int g = in.read();
        int b = in.read();
        in.read();

        this.color = new Color(r, g, b);
    }

    public short getSize() {
        return 5;
    }

    public String toString() {
        return "SetTextColor (" + this.color.toString() + ")";
    }
}
