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

## Download

The finished JAR files are attached to the
[releases](https://github.com/Peterwerno/WMFLibrary/releases).

## Build

In NetBeans: *File > Open Project* and choose this folder. On the command line:

```bash
mvn verify
```

The library is then in the folder `target`.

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

Supported are `path`, `rect`, `circle`, `ellipse`, `line`, `polyline`,
`polygon` and `text`, and the attribute `transform` for these elements and for
groups. Colors, lines and fonts set for a group or the whole drawing apply to
the elements inside. The file needs a `viewBox`.

- Style sheets, gradients, transparency and `display` are ignored. Text is
  always black, and so is `currentColor`.
- WMF has no curves in this form, so paths are converted to short lines. The
  content of `defs`, `symbol`, `clipPath`, `mask`, `marker` and `pattern` is not
  drawn, `use` is not supported.
- Of a list of fonts, only the first one is used.
- Text can be moved, scaled and rotated, but not skewed or mirrored. A pen has
  the same width in all directions, even if the drawing is scaled differently.
- WMF only knows integers. Drawings smaller than 4000 units are therefore stored
  with a higher resolution (up to 400 times); the size of the image stays the
  same.

## Changes

See [CHANGELOG.md](CHANGELOG.md).

## License

GNU Lesser General Public License, version 2.1 or (at your option) any later
version, see [LICENSE](LICENSE).
