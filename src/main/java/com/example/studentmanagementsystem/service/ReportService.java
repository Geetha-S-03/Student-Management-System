package com.example.studentmanagementsystem.service;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;

@Service
@Async("taskExecutor")
public class ReportService {

    public void generateReport() throws Exception {

        Document document = new Document();

        PdfWriter.getInstance(
                document,
                new FileOutputStream("student-report.pdf")
        );

        document.open();

        document.add(new Paragraph("Student Management Report"));
        document.add(new Paragraph("Report generated successfully!"));

        document.close();

        System.out.println("PDF Report Generated");
    }
}