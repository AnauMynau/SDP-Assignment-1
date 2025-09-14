package com.example.report;

public interface ReportBuilder<T> {
    ReportBuilder<T> setTitle(String title);
    ReportBuilder<T> setAuthor(String author);
    ReportBuilder<T> setDate(String dateIso);
    ReportBuilder<T> addSection(Section section);
    ReportBuilder<T> setFooter(String footer);

    T build();
}

