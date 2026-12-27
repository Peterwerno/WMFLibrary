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
 */
package com.werno.wmflib;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

import com.werno.wmflib.records.*;
import com.werno.wmflib.records.Record;
import com.werno.wmflib.records.objects.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/** Writes every record type, reads it again and compares the bytes. */
class RecordRoundTripTest {
    static short s(int value) {
        return (short)value;
    }

    static DIBitmap dib(int bitCount, Color[] colors, int byteCount) {
        byte[] bits = new byte[byteCount];
        for(int i=0; i<byteCount; i++) bits[i] = (byte)(i + 1);

        return new DIBitmap(new BitmapInfoHeader(2, 2, s(1), s(bitCount), BitmapInfoHeader.COMPRESSION_RGB, byteCount, 0, 0, 0, 0), colors, bits);
    }

    static Stream<Record> records() {
        PointS[] points = { new PointS(s(1), s(2)), new PointS(s(-3), s(4)), new PointS(s(5), s(6)) };
        PaletteEntry[] entries = { new PaletteEntry(Color.RED, PaletteEntry.PC_RESERVED), new PaletteEntry(Color.BLUE) };
        Scan scan = new Scan(s(1), s(2), new short[] { 3, 5 }, new short[] { 4, 6 });
        Region region = new Region(0, s(38), s(1), s(4), new Rect(s(1), s(2), s(3), s(4)), new Scan[] { scan });
        Bitmap16 bitmap = new Bitmap16(s(0), s(16), s(2), s(2), 1, 1, new byte[] { 1, 2, 3, 4 });
        DIBitmap trueColor = dib(24, null, 16);
        DIBitmap mono = dib(1, new Color[] { Color.BLACK, Color.ORANGE }, 8);

        ExtTextOut spaced = new ExtTextOut(s(1), s(2), "odd");
        spaced.setDx(new short[] { 7, 8, 9 });
        ExtTextOut clipped = new ExtTextOut(s(1), s(2), "even");
        clipped.setOptions(ExtTextOut.CLIPPED);

        Font font = new Font(s(-12), s(0), s(900), s(900), Font.WEIGHT_BOLD, true, true, false, Font.CHARSET_ANSI, 0, 0, 0, 0x22, "Arial");

        return Stream.of(
            new AnimatePalette(s(3), entries),
            new Arc(s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8)),
            new BitBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), null),
            new BitBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), bitmap),
            new Chord(s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8)),
            new CreateBrushIndirect(CreateBrushIndirect.BRUSHSTYLE_HATCHED, Color.PINK, CreateBrushIndirect.HATCHSTYLE_CROSS),
            new CreateFontIndirect("times", s(25)),
            new CreateFontIndirect("Courier", s(25)),
            new CreateFontIndirect("A name that is longer than the 31 allowed bytes", s(25)),
            new CreateFontIndirect(font),
            new CreatePalette(entries),
            new CreatePatternBrush(s(0), s(16), s(2), s(2), 1, 1, new byte[] { 1, 2, 3, 4 }),
            new CreatePenIndirect(Pen.PENSTYLE_DASH, s(3), Color.GREEN),
            new CreateRegion(region),
            new DIBBitBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), null),
            new DIBBitBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), trueColor),
            new DIBCreatePatternBrush(DIBCreatePatternBrush.STYLE_DIBPATTERNPT, DIBCreatePatternBrush.COLORUSAGE_RGB, mono),
            new DIBStretchBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8), null),
            new DIBStretchBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8), mono),
            new DeleteObject(s(2)),
            new Ellipse(s(1), s(2), s(3), s(4)),
            new Escape(Escape.ESCAPE_SETLINECAP, new byte[] { 1, 2, 3 }),
            new Escape(Escape.ESCAPE_NEWFRAME, new byte[0]),
            new ExcludeClipRect(s(1), s(2), s(3), s(4)),
            new ExtFloodFill(s(1), s(2), Color.CYAN, ExtFloodFill.MODE_FLOODFILLSURFACE),
            new ExtTextOut(s(1), s(2), "Hallo"),
            spaced,
            clipped,
            new FillRegion(s(1), s(2)),
            new FloodFill(s(1), s(2), Color.CYAN),
            new FrameRegion(s(1), s(2), s(3), s(4)),
            new IntersectClipRect(s(1), s(2), s(3), s(4)),
            new InvertRegion(s(1)),
            new LineTo(s(-1), s(2)),
            new MoveTo(s(1), s(-2)),
            new OffsetClipRgn(s(1), s(2)),
            new OffsetViewportOrg(s(1), s(2)),
            new OffsetWindowOrg(s(1), s(2)),
            new PaintRegion(s(1)),
            new PatBLT(s(1), s(2), s(3), s(4), 0x00F00021),
            new Pie(s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8)),
            new PolyLine(points),
            new PolyPolygon(new PointS[][] { points, points }),
            new Polygon(points),
            new RealizePalette(),
            new com.werno.wmflib.records.Rectangle(s(1), s(2), s(3), s(4)),
            new ResizePalette(s(4)),
            new RestoreDC(s(-1)),
            new RoundRect(s(1), s(2), s(3), s(4), s(5), s(6)),
            new SaveDC(),
            new ScaleViewportExt(s(1), s(2), s(3), s(4)),
            new ScaleWindowExt(s(1), s(2), s(3), s(4)),
            new SelectClipRegion(s(1)),
            new SelectObject(s(1)),
            new SelectPalette(s(1)),
            new SetBKColor(Color.MAGENTA),
            new SetBKMode(SetBKMode.BKMODE_OPAQUE),
            new SetDIBToDev(DIBitmap.COLORUSAGE_RGB, s(2), s(0), s(1), s(2), s(3), s(4), s(5), s(6), trueColor),
            new SetLayout(SetLayout.LAYOUT_RTL),
            new SetMapMode(SetMapMode.MAPMODE_ANISOTROPIC),
            new SetMapperFlags(1),
            new SetPalEntries(s(1), entries),
            new SetPixel(s(1), s(2), Color.RED),
            new SetPolyFillMode(SetPolyFillMode.FILLMODE_WINDING),
            new SetROP2(SetROP2.ROP2_COPYPEN),
            new SetRelAbs(),
            new SetStretchBLTMode(SetStretchBLTMode.STRETCHMODE_HALFTONE),
            new SetTextAlign(SetTextAlign.ALIGNMENT_CENTER),
            new SetTextCharExtra(s(3)),
            new SetTextColor(Color.ORANGE),
            new SetTextJustification(s(1), s(2)),
            new SetViewportExt(s(1), s(2)),
            new SetViewportOrg(s(1), s(2)),
            new SetWindowExt(s(1), s(2)),
            new SetWindowOrg(s(1), s(2)),
            new StretchBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8), null),
            new StretchBLT(0x00CC0020, s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8), bitmap),
            new StretchDIB(0x00CC0020, DIBitmap.COLORUSAGE_RGB, s(1), s(2), s(3), s(4), s(5), s(6), s(7), s(8), mono),
            new TextOut(s(1), s(2), "even"),
            new TextOut(s(1), s(2), "Grüße"));
    }

    static byte[] bytes(Record record) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        record.write(out);

        return out.toByteArray();
    }

    @ParameterizedTest
    @MethodSource("records")
    void survivesWritingAndReading(Record record) throws IOException {
        byte[] expected = bytes(record);
        ByteArrayInputStream in = new ByteArrayInputStream(expected);

        assertEquals(record.getSize() * 2, expected.length, "real size");
        assertEquals(record.getSize(), WMFConstants.readLittleEndianInt(in), "size field");

        WMFContainer container = new WMFContainer();
        container.addRecord(new Header(container));
        container.addRecord(record);
        container.addRecord(new EOF());
        ByteArrayOutputStream file = new ByteArrayOutputStream();
        container.write(file);

        WMFContainer copy = new WMFContainer();
        copy.read(new ByteArrayInputStream(file.toByteArray()));

        List<Record> records = copy.getRecords();
        assertEquals(3, records.size());
        assertSame(record.getClass(), records.get(1).getClass());
        assertArrayEquals(expected, bytes(records.get(1)));

        ByteArrayOutputStream again = new ByteArrayOutputStream();
        copy.write(again);
        assertArrayEquals(file.toByteArray(), again.toByteArray());
    }

    @Test
    void coversEveryFunctionCode() throws Exception {
        Set<Integer> expected = new TreeSet<>();
        for(Field field : WMFConstants.class.getFields()) {
            if(field.getName().startsWith("WMF_RECORD_")) expected.add(field.getShort(null) & 0xFFFF);
        }

        Set<Integer> actual = new TreeSet<>(Set.of((int)WMFConstants.WMF_RECORD_EOF));
        for(Record record : records().toList()) {
            byte[] data = bytes(record);
            actual.add((data[4] & 0xFF) | ((data[5] & 0xFF) << 8));
        }

        assertEquals(expected, actual);
    }

    /** The fields must not be swapped in the same way when writing and reading */
    @Test
    void frameRegionKeepsWidthAndHeight() throws IOException {
        byte[] data = bytes(new FrameRegion(s(1), s(2), s(30), s(40)));
        FrameRegion copy = new FrameRegion(new ByteArrayInputStream(data, 6, data.length - 6));

        assertEquals(30, copy.getWidth());
        assertEquals(40, copy.getHeight());
    }

    @Test
    void readsBitmapWithMasksAndPalette() throws IOException {
        for(DIBitmap dib : List.of(dib(4, colors(16), 8), dib(8, colors(256), 8))) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            dib.write(out);
            DIBitmap copy = new DIBitmap(new ByteArrayInputStream(out.toByteArray()), DIBitmap.COLORUSAGE_RGB);

            assertArrayEquals(dib.getColors(), copy.getColors());
            assertArrayEquals(dib.getBits(), copy.getBits());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        new BitmapInfoHeader(1, 1, s(1), s(16), BitmapInfoHeader.COMPRESSION_BITFIELDS, 4, 0, 0, 0, 0).write(out);
        for(int value : new int[] { 0xF800, 0x07E0, 0x001F, 0x12345678 }) WMFConstants.writeLittleEndian(out, value);
        DIBitmap masks = new DIBitmap(new ByteArrayInputStream(out.toByteArray()), DIBitmap.COLORUSAGE_RGB);
        assertArrayEquals(new byte[] { 0x78, 0x56, 0x34, 0x12 }, masks.getBits());

        ByteArrayOutputStream again = new ByteArrayOutputStream();
        masks.write(again);
        assertArrayEquals(out.toByteArray(), again.toByteArray());
    }

    private static Color[] colors(int count) {
        Color[] colors = new Color[count];
        for(int i=0; i<count; i++) colors[i] = new Color(i, 255 - i, i / 2);

        return colors;
    }
}
