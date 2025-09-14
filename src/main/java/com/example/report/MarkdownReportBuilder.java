package com.example.report;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class MarkdownReportBuilder implements ReportBuilder<String> {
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
                .append("# ").append(title).append("\n\n")
                .append("_Author:_ ").append(author).append("  \n")
                .append("_Date:_ ").append(date).append("\n\n");

        for (Section s : sections) {
            sb.append("## ").append(s.heading()).append("\n\n")
                    .append(s.body()).append("\n\n");
        }

        if (!isBlank(footer)) sb.append("---\n").append(footer).append("\n");
        return sb.toString();
    }

    private static String requireText(String v, String name) {
        if (isBlank(v)) throw new IllegalArgumentException(name + " must not be blank");
        return v.trim();
    }
    private static boolean isBlank(String s){ return s==null || s.trim().isEmpty(); }
}
