package com.nb.EmployeeManagement.service;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nb.EmployeeManagement.entity.Department;
import com.nb.EmployeeManagement.repository.DepartmentRepository;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.IOException;
import java.util.List;

@Service
public class PdfReportService {

	@Autowired
	DepartmentRepository departmentRepository;

	public void generateDepartmentReport(HttpServletResponse response) throws IOException, DocumentException {

		List<Department> departments = departmentRepository.findAll();

		Document document = new Document(PageSize.A4);
		PdfWriter.getInstance(document, response.getOutputStream());

		document.open();

		Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
		Font normalFont = new Font(Font.FontFamily.HELVETICA, 12);

		for (Department dept : departments) {

			Paragraph title = new Paragraph("Department: " + dept.getName(), titleFont);
			title.setSpacingAfter(10);
			document.add(title);

			Paragraph location = new Paragraph("Location: " + dept.getLocation(), normalFont);
			location.setSpacingAfter(20);
			document.add(location);

			PdfPTable table = new PdfPTable(5);
			table.setWidthPercentage(100);

			table.addCell("ID");
			table.addCell("Name");
			table.addCell("Email");
			table.addCell("Position");
			table.addCell("Salary");

			dept.getEmployees().forEach(emp -> {
				table.addCell(String.valueOf(emp.getId()));
				table.addCell(emp.getName());
				table.addCell(emp.getEmail());
				table.addCell(emp.getPosition());
				table.addCell(String.valueOf(emp.getSalary()));
			});

			document.add(table);

			document.newPage();
		}

		document.close();
	}

}
