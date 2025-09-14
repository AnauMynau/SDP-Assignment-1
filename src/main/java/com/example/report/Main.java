package com.example.report;

public class Main {
    public static void main(String[] args) {
        var data = ReportData.builder()
                .title("Team Weekly Status")
                .author("Inayatulla N.")
                .addSection(Section.of("Summary", "Project on track. No blockers."))
                .addSection(Section.of("Done", "- Implemented auth\n- Added CI"))
                .addSection(Section.of("Next", "- Release v1.2\n- Collect feedback"))
                .footer("Confidential · For internal use")
                .build();

        var director = new ReportDirector();

        String md = director.buildWeeklyStatus(new MarkdownReportBuilder(), data);
        String html = director.buildWeeklyStatus(new HtmlReportBuilder(), data);

        System.out.println("=== Markdown ===\n" + md);
        System.out.println("\n=== HTML ===\n" + html);
    }
}

