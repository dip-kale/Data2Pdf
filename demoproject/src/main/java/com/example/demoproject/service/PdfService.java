package com.example.demoproject.service;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.example.demoproject.entity.Employee;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class PdfService {

	public static ByteArrayInputStream employeePDFReport(List<Employee> employees) {
		Document document = new Document();
		ByteArrayOutputStream out = new ByteArrayOutputStream();

		try {
			PdfWriter.getInstance(document, out);
			document.open();

			// Add content to pdf file
			Font fontHeader = FontFactory.getFont(FontFactory.TIMES_BOLD, 22);
			Paragraph para = new Paragraph("Employee Structure", fontHeader);
			para.setAlignment(Element.ALIGN_CENTER);
			document.add(para);
			document.add(Chunk.NEWLINE);

			PdfPTable table = new PdfPTable(7);

			// Add Pdf Table Header
			Stream.of("ID", "Height", "Weight" , "Average", "Status", "Percentage","Total")
					.forEach(headerTitle -> {
						PdfPCell header = new PdfPCell();
						Font headFont = FontFactory.getFont(FontFactory.TIMES_BOLD);
						header.setBackgroundColor(Color.CYAN);
						header.setHorizontalAlignment(Element.ALIGN_CENTER);
						header.setBorderWidth(2);
						header.setPhrase(new Phrase(headerTitle, headFont));
						table.addCell(header);
					});

			for (Employee employee : employees) {
				PdfPCell idCell = new PdfPCell(new Phrase(String.valueOf(employee.getId())));
				idCell.setPaddingLeft(4);
				idCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				idCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(idCell);

				PdfPCell HeightCell = new PdfPCell(new Phrase(employee.getHeight()));
				HeightCell.setPaddingLeft(4);
				HeightCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				HeightCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				table.addCell(HeightCell);

				PdfPCell WeightCell = new PdfPCell(new Phrase(employee.getWeight()));
				WeightCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				WeightCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				WeightCell.setPaddingRight(4);
				table.addCell(WeightCell);

				

				PdfPCell AverageCell = new PdfPCell(new Phrase(String.valueOf(employee.getAverage())));
				AverageCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				AverageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				AverageCell.setPaddingRight(4);
				table.addCell(AverageCell);
				
				PdfPCell StatusCell = new PdfPCell(new Phrase((employee.getResult())));
				StatusCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				StatusCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				StatusCell.setPaddingRight(4);
				table.addCell(StatusCell);
				
				PdfPCell PercentageCell = new PdfPCell(new Phrase(String.valueOf(employee.getPercentage())));
				PercentageCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				PercentageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				PercentageCell.setPaddingRight(4);
				table.addCell(PercentageCell);
				
				PdfPCell TotalCell = new PdfPCell(new Phrase(String.valueOf(employee.getTotal())));
				TotalCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				TotalCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				TotalCell.setPaddingRight(4);
				table.addCell(TotalCell);
			}

			document.add(table);
			document.close();
		} catch (DocumentException e) {
			e.printStackTrace();
		}

		return new ByteArrayInputStream(out.toByteArray());
	}
}
