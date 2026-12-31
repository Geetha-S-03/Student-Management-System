package com.example.studentmanagementsystem.controller;
import com.example.studentmanagementsystem.service.ReportService;
import org.springframework.web.bind.annotation.*;

    @RestController
    public class ReportController {

        private final ReportService reportService;

        public ReportController(ReportService reportService) {
            this.reportService = reportService;
        }

        @GetMapping("/report/generate")
        public String generateReport() throws Exception {
            reportService.generateReport();
            return "Report generation started!";
        }
    }
