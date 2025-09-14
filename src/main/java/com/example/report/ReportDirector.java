package com.example.report;

import java.time.format.DateTimeFormatter;

public final class ReportDirector {
    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE;

    // Пример «преднастроенной сборки» еженедельного отчёта
    public <T> T buildWeeklyStatus(ReportBuilder<T> builder, ReportData data) {
        builder
                .setTitle(data.title())
                .setAuthor(data.author())
                .setDate(ISO.format(data.date()))
                .setFooter(data.footer());

        data.sections().forEach(builder::addSection);
        return builder.build();
    }
}

