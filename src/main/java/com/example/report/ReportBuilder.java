package com.example.report;

import java.time.LocalDate;

public interface ReportBuilder {
    ReportBuilder title(String title);
    ReportBuilder author(String author);
    ReportBuilder createdAt(LocalDate date);
    ReportBuilder format(ReportFormat format);
    ReportBuilder addSection(Section section);

    Report build();


}

