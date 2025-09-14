package com.example.report;

import java.time.LocalDate;

public class ReportDirector {

    public Report weeklyStatus(ReportBuilder b, String projectName, String author){
        return b.title("Weekly Status:" + projectName)
                .author(author)
                .createdAt(LocalDate.now())
                .format(ReportFormat.PDF)
                .addSection(new Section("Summary", "Key updates of the week."))
                .addSection(new Section("Done", "Completed tasks list."))
                .addSection(new Section("Planned", "Plan for next week."))
                .addSection(new Section("Risks", "Known risks & mitigations."))

                .build();

    }

    public Report onePager(ReportBuilder b, String title, String author, String text){
        return b.title(title)
                .author(author)
                .format(ReportFormat.HTML)
                .addSection(new Section("Overview", text))
                .build();
    }
}
