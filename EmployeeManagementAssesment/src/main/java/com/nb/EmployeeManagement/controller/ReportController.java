package com.nb.EmployeeManagement.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.itextpdf.text.DocumentException;
import com.nb.EmployeeManagement.service.PdfReportService;

@RestController
public class ReportController {

	private final PdfReportService pdfReportService;

	public ReportController(PdfReportService pdfReportService) {
		this.pdfReportService = pdfReportService;
	}

	@GetMapping("/api/report/pdf")
	public void generatePdf(HttpServletResponse response) throws IOException, DocumentException {

		response.setContentType("application/pdf");
		response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=department_report.pdf");

		pdfReportService.generateDepartmentReport(response);
	}
}
