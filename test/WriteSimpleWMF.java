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
 * WriteSimpleWMF.java
 *
 * Created on: 25-Feb-2010 22:46
 */

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import com.werno.wmflib.WMFContainer;
import com.werno.wmflib.records.*;
import com.werno.wmflib.records.objects.Pen;

/**
 * This is a test class that creates a simple WMF file
 *
 * @author Peter Werno
 */
public class WriteSimpleWMF {

    public WriteSimpleWMF() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }


    public byte[] firstFile = new byte[] {
        0x01, 0x00, 0x09, 0x00, 0x00, 0x03, 0x36, 0x00, 0x00, 0x00, 0x02, 0x00, 0x0C, 0x00, 0x00, 0x00,
        0x00, 0x00, 0x08, 0x00, 0x00, 0x00, (byte)0xFA, 0x02, 0x04, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
        (byte)0xFF, 0x00, 0x04, 0x00, 0x00, 0x00, 0x2D, 0x01, 0x00, 0x00, 0x07, 0x00, 0x00, 0x00, (byte)0xFC, 0x02,
        0x02, 0x00, 0x00, (byte)0xFF, 0x00, (byte)0xFF, 0x04, 0x00, 0x04, 0x00, 0x00, 0x00, 0x2C, 0x01, 0x01, 0x00,
        0x07, 0x00, 0x00, 0x00, 0x1B, 0x04, 0x46, 0x00, (byte)0x96, 0x00, 0x00, 0x00, 0x00, 0x00, 0x0C, 0x00,
        0x00, 0x00, 0x21, 0x05, 0x0C, 0x00, 0x48, 0x65, 0x6C, 0x6C, 0x6F, 0x20, 0x50, 0x65, 0x6F, 0x70,
        0x6C, 0x65, 0x0A, 0x00, 0x0A, 0x00, 0x03, 0x00, 0x00, 0x00, 0x00, 0x00
    };

    @Test
    public void writeSimpleWMF() throws IOException {
        FileOutputStream fos = new FileOutputStream("hardcoded.wmf");
        fos.write(firstFile);
        fos.close();
    }

    @Test
    public void createSimpleWMF() throws IOException {
        WMFContainer wrt = new WMFContainer();

        wrt.addRecord(new Placeable((short)(9000), (short)2800));
        wrt.addRecord(new Header(wrt));
        wrt.addRecord(new CreatePenIndirect(Pen.PENSTYLE_SOLID, (short)0, Color.BLUE));
        wrt.addRecord(new SelectObject((short)0));
        wrt.addRecord(new CreateBrushIndirect(CreateBrushIndirect.BRUSHSTYLE_SOLID, Color.RED, CreateBrushIndirect.HATCHSTYLE_HORIZONTAL));
        wrt.addRecord(new SelectObject((short)1));
        wrt.addRecord(new CreateFontIndirect("times", (short)25));
        wrt.addRecord(new SelectObject((short)2));
        wrt.addRecord(new Rectangle((short)0, (short)0, (short)0x0096, (short)0x0046));
        wrt.addRecord(new TextOut((short)0x000A, (short)0x000A, "Hello People"));
        wrt.addRecord(new TextOut((short)0x000A, (short)0x001A, "Hello People"));
        wrt.addRecord(new CreatePenIndirect(Pen.PENSTYLE_SOLID, (short)0, Color.GREEN));
        wrt.addRecord(new SelectObject((short)3));
        wrt.addRecord(new CreateBrushIndirect(CreateBrushIndirect.BRUSHSTYLE_SOLID, Color.YELLOW, CreateBrushIndirect.HATCHSTYLE_HORIZONTAL));
        wrt.addRecord(new SelectObject((short)4));
        wrt.addRecord(new Ellipse((short)150, (short)70, (short)300, (short)140));
        wrt.addRecord(new Chord((short)300, (short)0, (short)450, (short)70, (short)300, (short)35, (short)450, (short)35));
        wrt.addRecord(new SetTextColor(Color.ORANGE));
        wrt.addRecord(new SetBKMode(SetBKMode.BKMODE_TRANSPARENT));
        wrt.addRecord(new ExtTextOut((short)320, (short)10, "Hallo"));
        wrt.addRecord(new RoundRect((short)320, (short)90, (short)400, (short)130, (short)15, (short)15));
        wrt.addRecord(new MoveTo((short)(Math.random() * 450), (short)(Math.random() * 140)));
        for(int i=0; i<50; i++) {
            wrt.addRecord(new LineTo((short)(Math.random() * 450), (short)(Math.random() * 140)));
        }
        wrt.addRecord(new EOF());

        wrt.write(new FileOutputStream("test2.wmf"));
    }
}