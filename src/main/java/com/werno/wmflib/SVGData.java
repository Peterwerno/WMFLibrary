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
 */

package com.werno.wmflib;

import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses the values of the SVG attributes "d" (path data), "points" and
 * "transform"
 */
final class SVGData {
    private static final System.Logger LOG = System.getLogger(SVGData.class.getName());

    /** A number may directly follow the one before, as in "1.5.5-3" */
    private static final Pattern NUMBER = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
    private static final Pattern SEPARATOR = Pattern.compile("\\s*,?\\s*");
    private static final Pattern TRANSFORM = Pattern.compile("[\\s,]*([a-zA-Z]+)\\s*\\(([^)]*)\\)[\\s,]*");

    private final String data;
    private final Matcher number;
    private final Matcher separator;
    private int pos = 0;

    private SVGData(String data) {
        this.data = data;
        this.number = NUMBER.matcher(data);
        this.separator = SEPARATOR.matcher(data);
    }

    /**
     * Parses the data of a path. If it contains an error, the path ends there,
     * as the SVG specification demands.
     *
     * @param data (String) the path data, may be null
     * @return the path (Path2D)
     */
    static Path2D parsePath(String data) {
        Path2D.Double path = new Path2D.Double();
        if(data == null) return path;

        try {
            new SVGData(data).readPath(path);
        }
        catch (IllegalArgumentException iae) {
            LOG.log(System.Logger.Level.WARNING, "Error in path data: {0}", iae.getMessage());
        }

        return path;
    }

    /**
     * Parses a list of numbers
     *
     * @param data (String) the numbers, may be null
     * @return the numbers up to the end or the first error (double[])
     */
    static double[] parseNumbers(String data) {
        if(data == null) return new double[0];

        SVGData reader = new SVGData(data);
        List<Double> numbers = new ArrayList<>();
        while(reader.hasNumber()) numbers.add(reader.readNumber());
        if(reader.pos < data.length())
            LOG.log(System.Logger.Level.WARNING, "Error in list of numbers: {0}", data);

        return numbers.stream().mapToDouble(Double::doubleValue).toArray();
    }

    /**
     * Parses a list of transformations. An invalid list is ignored.
     *
     * @param data (String) the transformations, may be null
     * @return the resulting transformation (AffineTransform)
     */
    static AffineTransform parseTransform(String data) {
        AffineTransform result = new AffineTransform();
        if((data == null) || data.isBlank() || "none".equals(data.trim())) return result;

        Matcher matcher = TRANSFORM.matcher(data);
        int end = 0;
        while(matcher.find() && (matcher.start() == end)) {
            AffineTransform single = createTransform(matcher.group(1), parseNumbers(matcher.group(2)));
            if(single == null) break;

            result.concatenate(single);
            end = matcher.end();
        }

        if(end < data.length()) {
            LOG.log(System.Logger.Level.WARNING, "Unsupported transformation: {0}", data);
            return new AffineTransform();
        }

        return result;
    }

    /**
     * Creates a single transformation
     *
     * @param name (String) the name of the function
     * @param v (double[]) the parameters
     * @return the transformation, null if it is invalid (AffineTransform)
     */
    private static AffineTransform createTransform(String name, double[] v) {
        return switch(name + v.length) {
            case "matrix6" -> new AffineTransform(v);
            case "translate1" -> AffineTransform.getTranslateInstance(v[0], 0);
            case "translate2" -> AffineTransform.getTranslateInstance(v[0], v[1]);
            case "scale1" -> AffineTransform.getScaleInstance(v[0], v[0]);
            case "scale2" -> AffineTransform.getScaleInstance(v[0], v[1]);
            case "rotate1" -> AffineTransform.getRotateInstance(Math.toRadians(v[0]));
            case "rotate3" -> AffineTransform.getRotateInstance(Math.toRadians(v[0]), v[1], v[2]);
            case "skewX1" -> AffineTransform.getShearInstance(Math.tan(Math.toRadians(v[0])), 0);
            case "skewY1" -> AffineTransform.getShearInstance(0, Math.tan(Math.toRadians(v[0])));
            default -> null;
        };
    }

    /**
     * Skips white space and at most one comma
     */
    private void skipSeparator() {
        separator.region(pos, data.length());
        if(separator.lookingAt()) pos = separator.end();
    }

    private boolean hasNumber() {
        skipSeparator();
        number.region(pos, data.length());

        return number.lookingAt();
    }

    private double readNumber() {
        if(!hasNumber()) throw new IllegalArgumentException("number expected at position " + pos);
        pos = number.end();

        return Double.parseDouble(number.group());
    }

    /**
     * Reads a flag of an arc. Flags need no separator, as in "a1 1 0 015 5".
     */
    private boolean readFlag() {
        skipSeparator();
        char c = (pos < data.length()) ? data.charAt(pos) : ' ';
        if((c != '0') && (c != '1')) throw new IllegalArgumentException("flag expected at position " + pos);
        pos++;

        return c == '1';
    }

    /**
     * Reads the path data
     *
     * @param path (Path2D) the path to add the segments to
     */
    private void readPath(Path2D path) {
        double x = 0, y = 0;            // current point
        double startX = 0, startY = 0;  // start of the subpath
        double ctrlX = 0, ctrlY = 0;    // last control point, for S and T
        char last = ' ';
        char repeated = ' ';            // command for parameters without a letter
        boolean closed = false;

        while(true) {
            skipSeparator();
            if(pos >= data.length()) return;

            char command = data.charAt(pos);
            if("MmLlHhVvCcSsQqTtAaZz".indexOf(command) >= 0)
                pos++;
            else if((last == ' ') || (last == 'Z') || !hasNumber())
                throw new IllegalArgumentException("command expected at position " + pos);
            else
                command = repeated;     // more parameters for the same command

            char type = Character.toUpperCase(command);
            if((last == ' ') && (type != 'M'))
                throw new IllegalArgumentException("a path has to start with M");

            boolean relative = Character.isLowerCase(command);
            double dx = relative ? x : 0;
            double dy = relative ? y : 0;

            // After Z, a new subpath starts at the same point
            if(closed && (type != 'M') && (type != 'Z')) path.moveTo(x, y);
            closed = false;
            repeated = command;

            switch(type) {
                case 'M' -> {
                    x = dx + readNumber();
                    y = dy + readNumber();
                    startX = x;
                    startY = y;
                    path.moveTo(x, y);
                    repeated = relative ? 'l' : 'L';
                }
                case 'L' -> {
                    x = dx + readNumber();
                    y = dy + readNumber();
                    path.lineTo(x, y);
                }
                case 'H' -> {
                    x = dx + readNumber();
                    path.lineTo(x, y);
                }
                case 'V' -> {
                    y = dy + readNumber();
                    path.lineTo(x, y);
                }
                case 'C', 'S' -> {
                    double x1 = x, y1 = y;
                    if(type == 'C') {
                        x1 = dx + readNumber();
                        y1 = dy + readNumber();
                    }
                    else if((last == 'C') || (last == 'S')) {
                        x1 = 2 * x - ctrlX;
                        y1 = 2 * y - ctrlY;
                    }
                    ctrlX = dx + readNumber();
                    ctrlY = dy + readNumber();
                    x = dx + readNumber();
                    y = dy + readNumber();
                    path.curveTo(x1, y1, ctrlX, ctrlY, x, y);
                }
                case 'Q', 'T' -> {
                    if(type == 'Q') {
                        ctrlX = dx + readNumber();
                        ctrlY = dy + readNumber();
                    }
                    else {
                        boolean smooth = (last == 'Q') || (last == 'T');
                        ctrlX = smooth ? 2 * x - ctrlX : x;
                        ctrlY = smooth ? 2 * y - ctrlY : y;
                    }
                    x = dx + readNumber();
                    y = dy + readNumber();
                    path.quadTo(ctrlX, ctrlY, x, y);
                }
                case 'A' -> {
                    double rx = Math.abs(readNumber());
                    double ry = Math.abs(readNumber());
                    double angle = Math.toRadians(readNumber());
                    boolean large = readFlag();
                    boolean sweep = readFlag();
                    double toX = dx + readNumber();
                    double toY = dy + readNumber();
                    addArc(path, x, y, rx, ry, angle, large, sweep, toX, toY);
                    x = toX;
                    y = toY;
                }
                default -> {
                    path.closePath();
                    x = startX;
                    y = startY;
                    closed = true;
                }
            }
            last = type;
        }
    }

    /**
     * Adds an elliptical arc to a path. The center is calculated as described
     * in the SVG specification, "Conversion from endpoint to center
     * parameterization".
     */
    private static void addArc(Path2D path, double x1, double y1, double rx, double ry, double angle,
                               boolean large, boolean sweep, double x2, double y2) {
        if((x1 == x2) && (y1 == y2)) return;
        if((rx == 0) || (ry == 0)) {
            path.lineTo(x2, y2);
            return;
        }

        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        // Half of the distance in the coordinate system of the ellipse
        double hx = (cos * (x1 - x2) + sin * (y1 - y2)) / 2;
        double hy = (cos * (y1 - y2) - sin * (x1 - x2)) / 2;

        // Enlarge the ellipse if it is too small to reach both points
        double lambda = (hx * hx) / (rx * rx) + (hy * hy) / (ry * ry);
        if(lambda > 1) {
            rx *= Math.sqrt(lambda);
            ry *= Math.sqrt(lambda);
            lambda = 1;
        }

        double factor = Math.sqrt((1 - lambda) / lambda);
        if(large == sweep) factor = -factor;
        double cx = factor * rx * hy / ry;
        double cy = -factor * ry * hx / rx;

        double start = Math.toDegrees(Math.atan2((hy - cy) / ry, (hx - cx) / rx));
        double extent = Math.toDegrees(Math.atan2((-hy - cy) / ry, (-hx - cx) / rx)) - start;
        if(sweep && (extent < 0)) extent += 360;
        if(!sweep && (extent > 0)) extent -= 360;

        // Arc2D counts angles in the opposite direction
        Arc2D arc = new Arc2D.Double(-rx, -ry, 2 * rx, 2 * ry, -start, -extent, Arc2D.OPEN);
        AffineTransform position = AffineTransform.getTranslateInstance(
                (x1 + x2) / 2 + cos * cx - sin * cy, (y1 + y2) / 2 + sin * cx + cos * cy);
        position.rotate(angle);
        path.append(arc.getPathIterator(position), true);
    }
}
