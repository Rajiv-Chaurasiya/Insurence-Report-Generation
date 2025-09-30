package in.demo.util;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.openpdf.text.Document;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import in.demo.entity.CitizenPlan;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class PdfGenerator {

	public void pdfGenerator(HttpServletResponse response, List<CitizenPlan> all, File f) throws Exception {
		Document document = new Document(PageSize.A4);
		PdfWriter.getInstance(document, response.getOutputStream());
		PdfWriter.getInstance(document, new FileOutputStream(f));
		document.open();
		Paragraph p = new Paragraph("Citizen Plan Info");
		document.add(p);
		PdfPTable table = new PdfPTable(8);
		table.addCell("ID");
		table.addCell("Name");
		table.addCell("Gender");
		table.addCell("Plan Name");
		table.addCell("Plan Status");
		table.addCell("Denial Reason");
		table.addCell("Start Date");
		table.addCell("End Date");
		table.addCell("Amount");

		for(CitizenPlan a: all) {
			table.addCell(String.valueOf(a.getId()));
			table.addCell(a.getName());
			table.addCell(a.getGender());
			table.addCell(a.getPlanName());
			table.addCell(a.getPlanStatus());
			table.addCell(a.getDenialReason());
			table.addCell(a.getStartDate()+"");
			table.addCell(a.getEndDate()+"");
			table.addCell(String.valueOf(a.getBenifitAmt()));
				
		}
		
		document.add(table);
		document.close();
	}
}
