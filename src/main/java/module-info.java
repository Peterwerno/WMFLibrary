/**
 * Reads and writes WMF (Windows Metafile Format) files and converts simple
 * SVG files to WMF.
 */
module com.werno.wmflib {
    requires transitive java.desktop;
    requires transitive java.xml;

    exports com.werno.wmflib;
    exports com.werno.wmflib.records;
    exports com.werno.wmflib.records.objects;
}
