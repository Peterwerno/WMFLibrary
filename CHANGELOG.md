# Changelog

## 2.0.0 (2026-12-27)

First release on GitHub. Requires Java 25 or newer. Changes since the alpha
version of 2010 on SourceForge:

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
