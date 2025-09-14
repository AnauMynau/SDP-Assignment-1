package com.example.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class HtmlReportBuilder implements ReportBuilder<String> {
    private String title;
    private String author;
    private LocalDate date = LocalDate.now();
    private final List<Section> sections = new ArrayList<>();
    private String footer = "";

    @Override public ReportBuilder<String> setTitle(String title) { this.title = requireText(title, "title"); return this; }
    @Override public ReportBuilder<String> setAuthor(String author) { this.author = requireText(author, "author"); return this; }
    @Override public ReportBuilder<String> setDate(String dateIso) { this.date = LocalDate.parse(requireText(dateIso, "dateIso")); return this; }
    @Override public ReportBuilder<String> addSection(Section section) { sections.add(section); return this; }
    @Override public ReportBuilder<String> setFooter(String footer) { this.footer = footer == null ? "" : footer; return this; }

    @Override public String build() {
        if (isBlank(title) || isBlank(author) || sections.isEmpty())
            throw new IllegalStateException("Incomplete report: title, author and at least one section are required");

        var sb = new StringBuilder()
                .append("<!doctype html><html><head><meta charset='utf-8'><title>")
                .append(escape(title)).append("</title></head><body>")
                .append("<h1>").append(escape(title)).append("</h1>")
                .append("<p><em>Author:</em> ").append(escape(author))
                .append(" &nbsp; <em>Date:</em> ").append(date).append("</p>");

        for (Section s : sections) {
            sb.append("<h2>").append(escape(s.heading())).append("</h2>")
                    .append("<p>").append(escape(s.body())).append("</p>");
        }

        if (!isBlank(footer)) sb.append("<hr><footer>").append(escape(footer)).append("</footer>");
        return sb.append("</body></html>").toString();
    }

    private static String requireText(String v, String name) {
        if (isBlank(v)) throw new IllegalArgumentException(name + " must not be blank");
        return v.trim();
    }
    private static boolean isBlank(String s){ return s==null || s.trim().isEmpty(); }
    private static String escape(String s){ return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;"); }
}

