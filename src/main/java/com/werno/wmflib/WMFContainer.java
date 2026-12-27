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
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    /**
     * Returns all records in file order, e.g. after reading a file
     *
     * @return an unmodifiable view of the records (List)
     */
    public List<Record> getRecords() {
        return Collections.unmodifiableList(this.records);
    }

    /**
     * Adds a record at the end
     *
     * @param record (Record) the record
     */
    public void addRecord(Record record) {
        if(record.isObject()) this.objectCount++;

        // The placeable header is not a part of the metafile itself
        if(!(record instanceof Placeable)) {
            int size = record.getSize();

            // The header counts for the total size, but it is not a record
            if((size > maxRecordSize) && !(record instanceof Header)) maxRecordSize = size;
            totalRecordSize += size;
        }

        records.add(record);
    }

    /**
     * Writes the current container contents to a WMF Stream and closes it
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
        this.records = new ArrayList<>();
        this.objectCount = 0;
        this.totalRecordSize = 0;
        this.maxRecordSize = 0;

        int key = WMFConstants.readLittleEndianInt(in);

        // The placeable header is optional
        if(key == Placeable.PLACEABLE_KEY) {
            Placeable placeable = new Placeable();
            placeable.setHwmf(WMFConstants.readLittleEndianShort(in));
            placeable.read(in);
            addRecord(placeable);

            key = WMFConstants.readLittleEndianInt(in);
        }

        // Low word: type, high word: size of the header
        Header header = new Header(this, (short)key, WMFConstants.readLittleEndianShort(in));
        if(((header.getType() != Header.HEADER_TYPE_MEMORY) && (header.getType() != Header.HEADER_TYPE_DISK)) ||
           ((key >>> 16) != header.getSize()))
            throw new IOException("Not a WMF file");
        header.read(in);
        addRecord(header);

        Record record;
        do {
            // The size is given in 16 bit words, including size and function
            int length = WMFConstants.readLittleEndianInt(in);
            short function = WMFConstants.readLittleEndianShort(in);
            if((length < 3) || (length > Integer.MAX_VALUE / 2))
                throw new IOException("Invalid WMF record size: " + length);

            byte[] data = WMFConstants.readBytes(in, (length - 3) * 2);

            record = createRecord(function);
            try {
                record.read(new ByteArrayInputStream(data));
            }
            catch (EOFException eofe) {
                throw new IOException(String.format("WMF record 0x%04X is too short", function), eofe);
            }

            addRecord(record);
        } while(!(record instanceof EOF));
    }

    /**
     * Creates an empty record for the given function code
     *
     * @param function (short) the function code
     * @return the record, an UnknownRecord for unknown codes (Record)
     */
    private static Record createRecord(short function) {
        return switch (function) {
            case WMFConstants.WMF_RECORD_BITBLT -> new BitBLT();
            case WMFConstants.WMF_RECORD_DIBBITBLT -> new DIBBitBLT();
            case WMFConstants.WMF_RECORD_DIBSTRETCHBLT -> new DIBStretchBLT();
            case WMFConstants.WMF_RECORD_SETDIBTODEV -> new SetDIBToDev();
            case WMFConstants.WMF_RECORD_STRETCHBLT -> new StretchBLT();
            case WMFConstants.WMF_RECORD_STRETCHDIB -> new StretchDIB();
            case WMFConstants.WMF_RECORD_EOF -> new EOF();
            case WMFConstants.WMF_RECORD_ARC -> new Arc();
            case WMFConstants.WMF_RECORD_CHORD -> new Chord();
            case WMFConstants.WMF_RECORD_ELLIPSE -> new Ellipse();
            case WMFConstants.WMF_RECORD_EXTFLOODFILL -> new ExtFloodFill();
            case WMFConstants.WMF_RECORD_EXTTEXTOUT -> new ExtTextOut();
            case WMFConstants.WMF_RECORD_FILLREGION -> new FillRegion();
            case WMFConstants.WMF_RECORD_FLOODFILL -> new FloodFill();
            case WMFConstants.WMF_RECORD_FRAMEREGION -> new FrameRegion();
            case WMFConstants.WMF_RECORD_INVERTREGION -> new InvertRegion();
            case WMFConstants.WMF_RECORD_LINETO -> new LineTo();
            case WMFConstants.WMF_RECORD_PAINTREGION -> new PaintRegion();
            case WMFConstants.WMF_RECORD_PATBLT -> new PatBLT();
            case WMFConstants.WMF_RECORD_PIE -> new Pie();
            case WMFConstants.WMF_RECORD_POLYLINE -> new PolyLine();
            case WMFConstants.WMF_RECORD_POLYGON -> new Polygon();
            case WMFConstants.WMF_RECORD_POLYPOLYGON -> new PolyPolygon();
            case WMFConstants.WMF_RECORD_RECTANGLE -> new Rectangle();
            case WMFConstants.WMF_RECORD_ROUNDRECT -> new RoundRect();
            case WMFConstants.WMF_RECORD_SETPIXEL -> new SetPixel();
            case WMFConstants.WMF_RECORD_TEXTOUT -> new TextOut();
            case WMFConstants.WMF_RECORD_CREATEBRUSHINDIRECT -> new CreateBrushIndirect();
            case WMFConstants.WMF_RECORD_CREATEFONTINDIRECT -> new CreateFontIndirect();
            case WMFConstants.WMF_RECORD_CREATEPALETTE -> new CreatePalette();
            case WMFConstants.WMF_RECORD_CREATEPATTERNBRUSH -> new CreatePatternBrush();
            case WMFConstants.WMF_RECORD_CREATEPENINDIRECT -> new CreatePenIndirect();
            case WMFConstants.WMF_RECORD_CREATEREGION -> new CreateRegion();
            case WMFConstants.WMF_RECORD_DELETEOBJECT -> new DeleteObject();
            case WMFConstants.WMF_RECORD_DIBCREATEPATTERNBRUSH -> new DIBCreatePatternBrush();
            case WMFConstants.WMF_RECORD_SELECTCLIPREGION -> new SelectClipRegion();
            case WMFConstants.WMF_RECORD_SELECTOBJECT -> new SelectObject();
            case WMFConstants.WMF_RECORD_SELECTPALETTE -> new SelectPalette();
            case WMFConstants.WMF_RECORD_ANIMATEPALETTE -> new AnimatePalette();
            case WMFConstants.WMF_RECORD_EXCLUDECLIPRECT -> new ExcludeClipRect();
            case WMFConstants.WMF_RECORD_INTERSECTCLIPRECT -> new IntersectClipRect();
            case WMFConstants.WMF_RECORD_MOVETO -> new MoveTo();
            case WMFConstants.WMF_RECORD_OFFSETCLIPRGN -> new OffsetClipRgn();
            case WMFConstants.WMF_RECORD_OFFSETVIEWPORTORG -> new OffsetViewportOrg();
            case WMFConstants.WMF_RECORD_OFFSETWINDOWORG -> new OffsetWindowOrg();
            case WMFConstants.WMF_RECORD_REALIZEPALETTE -> new RealizePalette();
            case WMFConstants.WMF_RECORD_RESIZEPALETTE -> new ResizePalette();
            case WMFConstants.WMF_RECORD_RESTOREDC -> new RestoreDC();
            case WMFConstants.WMF_RECORD_SAVEDC -> new SaveDC();
            case WMFConstants.WMF_RECORD_SCALEVIEWPORTEXT -> new ScaleViewportExt();
            case WMFConstants.WMF_RECORD_SCALEWINDOWEXT -> new ScaleWindowExt();
            case WMFConstants.WMF_RECORD_SETBKCOLOR -> new SetBKColor();
            case WMFConstants.WMF_RECORD_SETBKMODE -> new SetBKMode();
            case WMFConstants.WMF_RECORD_SETLAYOUT -> new SetLayout();
            case WMFConstants.WMF_RECORD_SETMAPMODE -> new SetMapMode();
            case WMFConstants.WMF_RECORD_SETMAPPERFLAGS -> new SetMapperFlags();
            case WMFConstants.WMF_RECORD_SETPALENTRIES -> new SetPalEntries();
            case WMFConstants.WMF_RECORD_SETPOLYFILLMODE -> new SetPolyFillMode();
            case WMFConstants.WMF_RECORD_SETRELABS -> new SetRelAbs();
            case WMFConstants.WMF_RECORD_SETROP2 -> new SetROP2();
            case WMFConstants.WMF_RECORD_SETSTRETCHBLTMODE -> new SetStretchBLTMode();
            case WMFConstants.WMF_RECORD_SETTEXTALIGN -> new SetTextAlign();
            case WMFConstants.WMF_RECORD_SETTEXTCHAREXTRA -> new SetTextCharExtra();
            case WMFConstants.WMF_RECORD_SETTEXTCOLOR -> new SetTextColor();
            case WMFConstants.WMF_RECORD_SETTEXTJUSTIFICATION -> new SetTextJustification();
            case WMFConstants.WMF_RECORD_SETVIEWPORTEXT -> new SetViewportExt();
            case WMFConstants.WMF_RECORD_SETVIEWPORTORG -> new SetViewportOrg();
            case WMFConstants.WMF_RECORD_SETWINDOWEXT -> new SetWindowExt();
            case WMFConstants.WMF_RECORD_SETWINDOWORG -> new SetWindowOrg();
            case WMFConstants.WMF_RECORD_ESCAPE -> new Escape();
            default -> new UnknownRecord(function);
        };
    }
}
