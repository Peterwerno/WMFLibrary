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
 * WMFContainer.java
 *
 * Created on: 20-Feb-2010 21:56
 */

package com.werno.wmflib;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

import com.werno.wmflib.records.*;
// Explicit import, because java.lang.Record exists since Java 16
import com.werno.wmflib.records.Record;

/**
 * Writes a WMF File.
 *
 * @author Peter Werno
 */
public class WMFContainer {
    /** The container for the objects */
    private ArrayList<Record> records = new ArrayList<Record>();
    short objectCount = 0;
    int maxRecordSize = 0;
    int totalRecordSize = 0;

    /**
     * Creates a new instance of WMFContainer that writes to a byte array stream
     */
    public WMFContainer() {
        // Do nothing ...
    }

    /**
     * Returns the number of objects
     *
     * @return the number of objects (short)
     */
    public short getObjectCount() {
        return this.objectCount;
    }

    public int getMaxRecordSize() {
        return this.maxRecordSize;
    }

    public int getTotalRecordSize() {
        return this.totalRecordSize;
    }

    public void addRecord(Record record) {
        int size = record.getSize();

        if(record.isObject()) this.objectCount++;

        if(size > maxRecordSize) maxRecordSize = size;
        totalRecordSize += size;

        records.add(record);
    }

    /**
     * Writes the current container contents to a WMF Stream
     *
     * @param out (OutputStream) the stream to write to
     * @throws IOException
     */
    public void write(OutputStream out) throws IOException {
        int size = records.size();

        for(int i=0; i<size; i++) {
            Record rec = records.get(i);

            rec.write(out);
        }

        out.close();
    }

    /**
     * Reads a wmf file into this container
     *
     * @param in (InputStream) the stream to read from
     * @throws IOException
     */
    public void read(InputStream in) throws IOException {
        boolean eof = false;
        boolean first = true;

        this.records = new ArrayList<Record>();
        this.objectCount = 0;
        this.totalRecordSize = 0;
        this.maxRecordSize = 0;

        while(!eof) {
            int length = WMFConstants.readLittleEndianInt(in);
            short function = WMFConstants.readLittleEndianShort(in);

            if((length == Placeable.PLACEABLE_KEY) && first) {
                Placeable placeable = new Placeable();
                placeable.read(in);
                placeable.setHwmf(function);

                records.add(placeable);
            }
            else if(first) {
                Header header = new Header(this);
                header.read(in);

                records.add(header);
                
                first = false;
            }
            else {
                Record record = null;

                switch (function) {
                    case WMFConstants.WMF_RECORD_BITBLT:
                        record = new BitBLT();
                        break;

                    case WMFConstants.WMF_RECORD_DIBBITBLT:
                        record = new DIBBitBLT();
                        break;

                    case WMFConstants.WMF_RECORD_DIBSTRETCHBLT:
                        record = new DIBStretchBLT();
                        break;

                    case WMFConstants.WMF_RECORD_SETDIBTODEV:
                        record = new SetDIBToDev();
                        break;

                    case WMFConstants.WMF_RECORD_STRETCHBLT:
                        record = new StretchBLT();
                        break;

                    case WMFConstants.WMF_RECORD_STRETCHDIB:
                        record = new StretchDIB();
                        break;

                    case WMFConstants.WMF_RECORD_EOF:
                        record = new EOF();
                        eof = true;
                        break;

                    case WMFConstants.WMF_RECORD_ARC:
                        record = new Arc();
                        break;

                    case WMFConstants.WMF_RECORD_CHORD:
                        record = new Chord();
                        break;

                    case WMFConstants.WMF_RECORD_ELLIPSE:
                        record = new Ellipse();
                        break;

                    case WMFConstants.WMF_RECORD_EXTFLOODFILL:
                        record = new ExtFloodFill();
                        break;

                    case WMFConstants.WMF_RECORD_EXTTEXTOUT:
                        record = new ExtTextOut();
                        break;

                    case WMFConstants.WMF_RECORD_FILLREGION:
                        record = new FillRegion();
                        break;

                    case WMFConstants.WMF_RECORD_FLOODFILL:
                        record = new FloodFill();
                        break;

                    case WMFConstants.WMF_RECORD_FRAMEREGION:
                        record = new FrameRegion();
                        break;

                    case WMFConstants.WMF_RECORD_INVERTREGION:
                        record = new InvertRegion();
                        break;

                    case WMFConstants.WMF_RECORD_LINETO:
                        record = new LineTo();
                        break;

                    case WMFConstants.WMF_RECORD_PAINTREGION:
                        record = new PaintRegion();
                        break;

                    case WMFConstants.WMF_RECORD_PATBLT:
                        record = new PatBLT();
                        break;

                    case WMFConstants.WMF_RECORD_PIE:
                        record = new Pie();
                        break;

                    case WMFConstants.WMF_RECORD_POLYLINE:
                        record = new PolyLine();
                        break;

                    case WMFConstants.WMF_RECORD_POLYGON:
                        record = new Polygon();
                        break;

                    case WMFConstants.WMF_RECORD_POLYPOLYGON:
                        record = new PolyPolygon();
                        break;

                    case WMFConstants.WMF_RECORD_RECTANGLE:
                        record = new Rectangle();
                        break;

                    case WMFConstants.WMF_RECORD_ROUNDRECT:
                        record = new RoundRect();
                        break;

                    case WMFConstants.WMF_RECORD_SETPIXEL:
                        record = new SetPixel();
                        break;

                    case WMFConstants.WMF_RECORD_TEXTOUT:
                        record = new TextOut();
                        break;

                    case WMFConstants.WMF_RECORD_CREATEBRUSHINDIRECT:
                        record = new CreateBrushIndirect();
                        break;

                    case WMFConstants.WMF_RECORD_CREATEFONTINDIRECT:
                        record = new CreateFontIndirect();
                        break;

                    case WMFConstants.WMF_RECORD_CREATEPALETTE:
                        record = new CreatePalette();
                        break;

                    case WMFConstants.WMF_RECORD_CREATEPATTERNBRUSH:
                        record = new CreatePatternBrush();
                        break;

                    case WMFConstants.WMF_RECORD_CREATEPENINDIRECT:
                        record = new CreatePenIndirect();
                        break;

                    case WMFConstants.WMF_RECORD_CREATEREGION:
                        record = new CreateRegion();
                        break;

                    case WMFConstants.WMF_RECORD_DELETEOBJECT:
                        record = new DeleteObject();
                        break;

                    case WMFConstants.WMF_RECORD_DIBCREATEPATTERNBRUSH:
                        record = new DIBCreatePatternBrush();
                        break;

                    case WMFConstants.WMF_RECORD_SELECTCLIPREGION:
                        record = new SelectClipRegion();
                        break;

                    case WMFConstants.WMF_RECORD_SELECTOBJECT:
                        record = new SelectObject();
                        break;

                    case WMFConstants.WMF_RECORD_SELECTPALETTE:
                        record = new SelectPalette();
                        break;

                    case WMFConstants.WMF_RECORD_ANIMATEPALETTE:
                        record = new AnimatePalette();
                        break;

                    case WMFConstants.WMF_RECORD_EXCLUDECLIPRECT:
                        record = new ExcludeClipRect();
                        break;

                    case WMFConstants.WMF_RECORD_INTERSECTCLIPRECT:
                        record = new IntersectClipRect();
                        break;

                    case WMFConstants.WMF_RECORD_MOVETO:
                        record = new MoveTo();
                        break;

                    case WMFConstants.WMF_RECORD_OFFSETCLIPRGN:
                        record = new OffsetClipRgn();
                        break;

                    case WMFConstants.WMF_RECORD_OFFSETVIEWPORTORG:
                        record = new OffsetViewportOrg();
                        break;

                    case WMFConstants.WMF_RECORD_OFFSETWINDOWORG:
                        record = new OffsetWindowOrg();
                        break;

                    case WMFConstants.WMF_RECORD_REALIZEPALETTE:
                        record = new RealizePalette();
                        break;

                    case WMFConstants.WMF_RECORD_RESIZEPALETTE:
                        record = new ResizePalette();
                        break;

                    case WMFConstants.WMF_RECORD_RESTOREDC:
                        record = new RestoreDC();
                        break;

                    case WMFConstants.WMF_RECORD_SAVEDC:
                        record = new SaveDC();
                        break;

                    case WMFConstants.WMF_RECORD_SCALEVIEWPORTEXT:
                        record = new ScaleViewportExt();
                        break;

                    case WMFConstants.WMF_RECORD_SCALEWINDOWEXT:
                        record = new ScaleWindowExt();
                        break;

                    case WMFConstants.WMF_RECORD_SETBKCOLOR:
                        record = new SetBKColor();
                        break;

                    case WMFConstants.WMF_RECORD_SETBKMODE:
                        record = new SetBKMode();
                        break;

                    case WMFConstants.WMF_RECORD_SETLAYOUT:
                        record = new SetLayout();
                        break;

                    case WMFConstants.WMF_RECORD_SETMAPMODE:
                        record = new SetMapMode();
                        break;

                    case WMFConstants.WMF_RECORD_SETMAPPERFLAGS:
                        record = new SetMapperFlags();
                        break;

                    case WMFConstants.WMF_RECORD_SETPALENTRIES:
                        record = new SetPalEntries();
                        break;

                    case WMFConstants.WMF_RECORD_SETPOLYFILLMODE:
                        record = new SetPolyFillMode();
                        break;

                    case WMFConstants.WMF_RECORD_SETRELABS:
                        record = new SetRelAbs();
                        break;

                    case WMFConstants.WMF_RECORD_SETROP2:
                        record = new SetROP2();
                        break;

                    case WMFConstants.WMF_RECORD_SETSTRETCHBLTMODE:
                        record = new SetStretchBLTMode();
                        break;

                    case WMFConstants.WMF_RECORD_SETTEXTALIGN:
                        record = new SetTextAlign();
                        break;

                    case WMFConstants.WMF_RECORD_SETTEXTCHAREXTRA:
                        record = new SetTextCharExtra();
                        break;

                    case WMFConstants.WMF_RECORD_SETTEXTCOLOR:
                        record = new SetTextColor();
                        break;

                    case WMFConstants.WMF_RECORD_SETTEXTJUSTIFICATION:
                        record = new SetTextJustification();
                        break;

                    case WMFConstants.WMF_RECORD_SETVIEWPORTEXT:
                        record = new SetViewportExt();
                        break;

                    case WMFConstants.WMF_RECORD_SETVIEWPORTORG:
                        record = new SetViewportOrg();
                        break;

                    case WMFConstants.WMF_RECORD_SETWINDOWEXT:
                        record = new SetWindowExt();
                        break;

                    case WMFConstants.WMF_RECORD_SETWINDOWORG:
                        record = new SetWindowOrg();
                        break;

                    case WMFConstants.WMF_RECORD_ESCAPE:
                        record = new Escape();
                        break;
                }

                byte[] buffer = new byte[length*2];
                for(int i=0; i<length*2; i++) {
                    buffer[i] = (byte)in.read();
                }
                // TODO: Use the read(byte[]) - method

                ByteArrayInputStream bais = new ByteArrayInputStream(buffer);

                record.read(bais);
                
                this.records.add(record);
            }
        }
    }
}
