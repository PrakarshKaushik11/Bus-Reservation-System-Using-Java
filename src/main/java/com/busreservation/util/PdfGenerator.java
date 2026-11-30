package com.busreservation.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

/**
 * Minimal single/multi-page PDF generator.
 * Supports text (Helvetica base-14 fonts) plus simple vector drawing:
 * filled rectangles (with optional per-corner rounded radius), lines and circles.
 */
public class PdfGenerator {

    public static class TextLine {
        public final String text;
        public final float x;
        public final float y;
        public final float size;
        public final boolean bold;
        public final float r;
        public final float g;
        public final float b;

        public TextLine(String text, float x, float y, float size, boolean bold) {
            this(text, x, y, size, bold, 0.10f, 0.14f, 0.20f);
        }

        public TextLine(String text, float x, float y, float size, boolean bold, float r, float g, float b) {
            this.text = text;
            this.x = x;
            this.y = y;
            this.size = size;
            this.bold = bold;
            this.r = r;
            this.g = g;
            this.b = b;
        }
    }

    /** A filled rectangle in PDF user-space (origin bottom-left). */
    public static class Rect {
        public final float x;
        public final float y;
        public final float w;
        public final float h;
        public final float r;
        public final float g;
        public final float b;
        public final float radius; // corner radius, 0 for square

        public Rect(float x, float y, float w, float h, float r, float g, float b) {
            this(x, y, w, h, r, g, b, 0);
        }

        public Rect(float x, float y, float w, float h, float r, float g, float b, float radius) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.r = r;
            this.g = g;
            this.b = b;
            this.radius = radius;
        }
    }

    /** A stroked line segment. */
    public static class Line {
        public final float x1;
        public final float y1;
        public final float x2;
        public final float y2;
        public final float width;
        public final float r;
        public final float g;
        public final float b;
        public final boolean dashed;

        public Line(float x1, float y1, float x2, float y2, float width, float r, float g, float b, boolean dashed) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
            this.width = width;
            this.r = r;
            this.g = g;
            this.b = b;
            this.dashed = dashed;
        }
    }

    /** A single page with text + shapes. */
    public static class Page {
        public final List<TextLine> texts = new java.util.ArrayList<>();
        public final List<Rect> rects = new java.util.ArrayList<>();
        public final List<Line> lines = new java.util.ArrayList<>();
    }

    public static void writePages(File file, List<Page> pages) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        java.util.Map<Integer, Integer> offsets = new java.util.HashMap<>();

        final float PAGE_W = 595;
        final float PAGE_H = 842;

        int numPages = pages.size();
        int totalObjects = 4 + numPages * 2;

        writeString(out, "%PDF-1.4\n%\u00E2\u00E3\u00CF\u00D3\n");

        offsets.put(1, out.size());
        writeString(out, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.put(2, out.size());
        StringBuilder kids = new StringBuilder();
        for (int i = 0; i < numPages; i++) {
            kids.append(5 + i * 2).append(" 0 R ");
        }
        writeString(out, "2 0 obj\n<< /Type /Pages /Kids [" + kids.toString().trim() + "] /Count " + numPages + " >>\nendobj\n");

        offsets.put(3, out.size());
        writeString(out, "3 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>\nendobj\n");

        offsets.put(4, out.size());
        writeString(out, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold /Encoding /WinAnsiEncoding >>\nendobj\n");

        for (int i = 0; i < numPages; i++) {
            int pageObj = 5 + i * 2;
            int contentObj = 6 + i * 2;

            offsets.put(pageObj, out.size());
            writeString(out, pageObj + " 0 obj\n");
            writeString(out, "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 " + PAGE_W + " " + PAGE_H + "] " +
                    "/Contents " + contentObj + " 0 R " +
                    "/Resources << /Font << /F1 3 0 R /F2 4 0 R >> >> >>\n");
            writeString(out, "endobj\n");

            Page page = pages.get(i);
            StringBuilder content = new StringBuilder();

            // Shapes first (behind text)
            for (Rect rect : page.rects) {
                content.append(setFillColor(rect.r, rect.g, rect.b));
                if (rect.radius > 0) {
                    content.append(roundedRectPath(rect.x, rect.y, rect.w, rect.h, rect.radius));
                } else {
                    content.append(rect.x).append(' ').append(rect.y).append(' ')
                            .append(rect.w).append(' ').append(rect.h).append(" re\n");
                }
                content.append("f\n");
            }

            for (Line line : page.lines) {
                content.append(setStrokeColor(line.r, line.g, line.b))
                        .append(line.width).append(" w\n");
                if (line.dashed) {
                    content.append("[4 4] 0 d\n");
                } else {
                    content.append("[] 0 d\n");
                }
                content.append(line.x1).append(' ').append(line.y1).append(" m ")
                        .append(line.x2).append(' ').append(line.y2).append(" l S\n");
            }

            for (TextLine line : page.texts) {
                String safeText = escapePdfText(line.text);
                String font = line.bold ? "F2" : "F1";
                content.append(setFillColor(line.r, line.g, line.b));
                content.append("BT /").append(font).append(" ").append(line.size).append(" Tf ")
                        .append(line.x).append(" ").append(line.y).append(" Td ")
                        .append("(").append(safeText).append(") Tj ET\n");
            }

            byte[] contentBytes = content.toString().getBytes(StandardCharsets.US_ASCII);
            offsets.put(contentObj, out.size());
            writeString(out, contentObj + " 0 obj\n");
            writeString(out, "<< /Length " + contentBytes.length + " >>\n");
            writeString(out, "stream\n");
            out.write(contentBytes);
            writeString(out, "endstream\n");
            writeString(out, "endobj\n");
        }

        int xrefPos = out.size();
        writeString(out, "xref\n0 " + (totalObjects + 1) + "\n");
        writeString(out, "0000000000 65535 f \n");
        for (int i = 1; i <= totalObjects; i++) {
            int off = offsets.get(i);
            writeString(out, String.format("%010d 00000 n \n", off));
        }

        writeString(out, "trailer\n<< /Size " + (totalObjects + 1) + " /Root 1 0 R >>\n");
        writeString(out, "startxref\n" + xrefPos + "\n%%EOF\n");

        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(out.toByteArray());
        }
    }

    private static String setFillColor(float r, float g, float b) {
        return String.format(Locale.US, "%.3f %.3f %.3f rg\n", r, g, b);
    }

    private static String setStrokeColor(float r, float g, float b) {
        return String.format(Locale.US, "%.3f %.3f %.3f RG\n", r, g, b);
    }

    /** Emit a rounded-rectangle path using bezier curves. */
    private static String roundedRectPath(float x, float y, float w, float h, float r) {
        float r2 = Math.min(r, Math.min(w, h) / 2f);
        StringBuilder sb = new StringBuilder();
        // start at left + radius, bottom
        sb.append(x + r2).append(' ').append(y).append(" m\n");
        // bottom-left corner
        sb.append(x).append(' ').append(y).append(' ').append(x).append(' ').append(y + r2)
                .append(' ').append(x + r2).append(' ').append(y + r2).append(" c\n");
        // left edge + top-left corner
        sb.append(x + r2).append(' ').append(y + h).append(" l\n");
        sb.append(x).append(' ').append(y + h - r2).append(' ').append(x).append(' ').append(y + h)
                .append(' ').append(x + r2).append(' ').append(y + h).append(" c\n");
        // top edge + top-right corner
        sb.append(x + w - r2).append(' ').append(y + h).append(" l\n");
        sb.append(x + w - r2).append(' ').append(y + h).append(' ').append(x + w).append(' ').append(y + h - r2)
                .append(' ').append(x + w).append(' ').append(y + h - r2).append(" c\n");
        // right edge + bottom-right corner
        sb.append(x + w).append(' ').append(y + r2).append(" l\n");
        sb.append(x + w).append(' ').append(y + r2).append(' ').append(x + w).append(' ').append(y)
                .append(' ').append(x + w - r2).append(' ').append(y).append(" c\n");
        sb.append("h\n");
        return sb.toString();
    }

    private static String escapePdfText(String text) {
        if (text == null) return "";
        return text
                .replace("\\", "\\\\")
                .replace("(", "\\(")
                .replace(")", "\\)")
                .replace("\u20B9", "Rs.")
                .replace("\u2192", "->")
                .replace("\u2190", "<-")
                .replace("\u2022", "*")
                .replace("\u2014", "--")
                .replace("\u2013", "-")
                .replaceAll("[^\\x20-\\x7E]", "");
    }

    private static void writeString(ByteArrayOutputStream out, String s) {
        out.write(s.getBytes(StandardCharsets.US_ASCII), 0, s.length());
    }
}