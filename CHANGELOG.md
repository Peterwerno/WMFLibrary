# Changelog

## 0.10.0 (2026-12-27)

- SVG converter: paths (`path`) with all commands, including curves and arcs
- SVG converter: transformations (`transform`) for all elements and groups
- SVG converter: text has the right size and starts exactly at its position;
  before, it was 10 to 20 % too small and too far to the left
- SVG converter: `text-anchor` is supported, and the first font of a list like
  `Georgia, serif` is used
- SVG converter: colors, lines and fonts are inherited from groups and from the
  `svg` element. `currentColor` is drawn black.
- SVG converter: `stroke-opacity="0"` only hides the outline, not the whole
  element; `visibility` works for lines, polylines and polygons, too
- SVG converter: small drawings are stored with a higher resolution, so that
  coordinates are not rounded to whole SVG units anymore. The coordinates in the
  WMF file are larger than before, the size of the image is the same.
- SVG converter: `fill-rule` is supported. Polygons with crossing lines are
  filled completely by default, as SVG demands.
- SVG converter: the content of `defs`, `clipPath` and similar elements is not
  drawn anymore

## 0.9.0 (2026-12-27)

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
