package com.example.report;

public class App {
    public static void main(String[] args) {

        Report manual = new DefaultReportBuilder()
                .title("Quarterly Sales Q3")
                .author("Inayatulla Noyan")
                .format(ReportFormat.DOCX)
                .addSection(new Section("Executive Summary", "Revenue grew by 12%."))
                .addSection(new Section("Details", "Breakdown by region and product."))
                .build();


        ReportDirector director = new ReportDirector();

        Report weekly = director.weeklyStatus(new DefaultReportBuilder(),
                "Student Management System", "Inayatulla Noyan");

        Report onePager = director.onePager(new DefaultReportBuilder(),
                "Research Plan", "Inayatulla", "Goals, methods, timeline");


        printReport("Manual (Builder)", manual);
        printReport("Weekly (Director)", weekly);
        printReport("OnePager (Director)", onePager);

    }

    private static void printReport(String label, Report r) {
        System.out.println("==== " + label + " ====");
        System.out.println("Title   : " + r.title());
        System.out.println("Author  : " + r.author());
        System.out.println("Created : " + r.createdAt());
        System.out.println("Format  : " + r.format());
        System.out.println("Sections:");
        int i = 1;
        for (Section s : r.sections()) {
            System.out.println("  " + (i++) + ") " + s.heading() + " — " + s.body());
        }
        System.out.println();
    }





}

