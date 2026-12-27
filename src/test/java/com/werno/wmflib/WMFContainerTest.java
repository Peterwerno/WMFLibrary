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
import java.util.Arrays;
import java.util.HexFormat;

import com.werno.wmflib.records.*;
import com.werno.wmflib.records.objects.Pen;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(10)
class WMFContainerTest {
    /** The hand-coded file of the original test from 2010 */
    private static final byte[] HARDCODED = HexFormat.of().parseHex("""
            010009000003360000000200 0C0000000000
            08000000FA020400000000000000FF00
            040000002D010000
            07000000FC02020000FF00FF0400
            040000002C010100
            070000001B0446009600 00000000
            0C00000021050C0048656C6C6F2050656F706C650A000A00
            030000000000""".replaceAll("\\s", ""));

    private static byte[] write(WMFContainer container) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        container.write(out);

        return out.toByteArray();
    }

    private static WMFContainer read(byte[] data) throws IOException {
        WMFContainer container = new WMFContainer();
        container.read(new ByteArrayInputStream(data));

        return container;
    }

    private static WMFContainer drawing() {
        WMFContainer wmf = new WMFContainer();
        wmf.addRecord(new Placeable((short)9000, (short)2800));
        wmf.addRecord(new Header(wmf));
        wmf.addRecord(new CreatePenIndirect(Pen.PENSTYLE_SOLID, (short)0, Color.BLUE));
        wmf.addRecord(new SelectObject((short)0));
        wmf.addRecord(new CreateFontIndirect("times", (short)25));
        wmf.addRecord(new SelectObject((short)1));
        wmf.addRecord(new TextOut((short)10, (short)26, "Hello People"));
        wmf.addRecord(new EOF());

        return wmf;
    }

    @Test
    void readsAndRewritesHardcodedFile() throws IOException {
        WMFContainer container = read(HARDCODED);

        assertEquals(8, container.getRecords().size());
        assertEquals("TextOut (10,10): \"Hello People\"", container.getRecords().get(6).toString());

        // The unused fourth byte of the brush color is always written as zero
        byte[] expected = HARDCODED.clone();
        expected[53] = 0;
        assertArrayEquals(expected, write(container));
    }

    @Test
    void readsOwnPlaceableFile() throws IOException {
        byte[] data = write(drawing());
        WMFContainer copy = read(data);

        assertEquals(2, copy.getObjectCount());
        assertArrayEquals(data, write(copy));
    }

    @Test
    void headerValuesFollowTheSpecification() throws IOException {
        byte[] data = write(drawing());

        // XOR of all words including the checksum is zero
        ByteArrayInputStream in = new ByteArrayInputStream(data);
        int xor = 0;
        for(int i=0; i<11; i++) xor ^= WMFConstants.readLittleEndianShort(in);
        assertEquals(0, xor);

        // The size field does not contain the 22 bytes of the placeable header
        in.skip(6);
        assertEquals((data.length - 22) / 2, WMFConstants.readLittleEndianInt(in));
    }

    @Test
    void keepsUnknownRecords() throws IOException {
        // Total size: 9 (header) + 5 (unknown) + 3 (EOF) words
        byte[] data = HexFormat.of().parseHex("010009000003110000000000050000000000"
                + "050000003412AABBCCDD" + "030000000000");
        WMFContainer container = read(data);

        assertInstanceOf(UnknownRecord.class, container.getRecords().get(1));
        assertArrayEquals(data, write(container));
    }

    @Test
    void rejectsDamagedFilesWithoutHanging() {
        for(int length=0; length<HARDCODED.length; length++) {
            byte[] truncated = Arrays.copyOf(HARDCODED, length);
            assertThrows(IOException.class, () -> read(truncated), "length " + length);
        }
        assertThrows(IOException.class, () -> read("<svg xmlns='http://www.w3.org/2000/svg'/>".getBytes()));
    }

    @Test
    void writesTextInWindowsCharacterSet() throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        new TextOut((short)0, (short)0, "ä€").write(out);

        assertEquals("070000002105" + "0200" + "e480" + "00000000", HexFormat.of().formatHex(out.toByteArray()));
    }
}
