# WMFLibrary

A Java library to read and write WMF (Windows Metafile Format) graphics files.
It also contains a simple converter from SVG to WMF.

The project was started in 2010 on
[SourceForge](https://sourceforge.net/projects/wmflibrary/). The history of the
SVN repository is part of this Git repository; the tag `svn-import` marks its
last state.

## Requirements

- Java 25 or newer
- Maven 3.9 or newer (included in NetBeans)

There are no other dependencies. Xerces is not needed anymore.

## Build

In NetBeans: *File > Open Project* and choose this folder. On the command line:

```bash
mvn verify
```

The library is then in `target/wmflibrary-2.0.0-SNAPSHOT.jar`.

## Usage

Write a file:

```java
WMFContainer wmf = new WMFContainer();
wmf.addRecord(new Placeable((short)450, (short)140));
wmf.addRecord(new Header(wmf));
wmf.addRecord(new CreatePenIndirect(Pen.PENSTYLE_SOLID, (short)0, Color.BLUE));
wmf.addRecord(new SelectObject((short)0));
wmf.addRecord(new Rectangle((short)0, (short)0, (short)150, (short)70));
wmf.addRecord(new EOF());
wmf.write(new FileOutputStream("drawing.wmf"));     // closes the stream
```

Read a file:

```java
WMFContainer wmf = new WMFContainer();
try (InputStream in = new BufferedInputStream(new FileInputStream("drawing.wmf"))) {
    wmf.read(in);
}
wmf.getRecords().forEach(System.out::println);
```

Convert SVG to WMF (`convertgz` does the same for compressed `.svgz` files):

```java
SVG2WMF.convert(new FileInputStream("drawing.svg"), new FileOutputStream("drawing.wmf"));
```

`com.werno.wmflib.records.Record` has the same name as `java.lang.Record`. If
you use the type together with `import com.werno.wmflib.records.*`, import it
explicitly as well.

### Limits of the SVG converter

Supported are `rect`, `circle`, `ellipse`, `line`, `polyline`, `polygon` and
`text`, and the file needs a `viewBox`. Paths, transformations, style sheets,
gradients and styles inherited from groups are ignored. Text is always black.
Coordinates are rounded to integers.

## Changes since the version of 2010

- Maven project for Java 25 with a module descriptor (`com.werno.wmflib`)
- `getSize()` returns `int` instead of `short`, so that large bitmaps work.
  Own implementations of `Record` or `RecordObject` have to be adapted.
- Reading files works; before, it failed even for files written by the library
- `WMFContainer.getRecords()` gives access to the records
- Records with an unknown type are kept as `UnknownRecord`
- Device-independent bitmaps are read and written completely
- Correct checksum and size in the file headers
- Fixed the records DIBBitBLT, DIBStretchBLT, SetMapperFlags, ExtFloodFill,
  ExtTextOut, Escape, FrameRegion, StretchDIB and the region scans
- Text is always stored in the Windows character set (windows-1252)
- SVG converter: the drawing fills the image, reused fill colors are correct,
  decimals, color names and `fill="..."` attributes are understood

## License

GNU Lesser General Public License, version 2.1 or (at your option) any later
version, see [LICENSE](LICENSE).
