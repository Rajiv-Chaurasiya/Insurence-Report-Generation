package in.demo.service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.ExcelGeneralNumberFormat;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.openpdf.text.Document;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import in.demo.binding.SearchRequest;
import in.demo.entity.CitizenPlan;
import in.demo.repo.CitizenRepo;
import in.demo.util.EmailUtils;
import in.demo.util.ExcelGenerator;
import in.demo.util.PdfGenerator;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class RequestSearchImpl implements RequestSearch {
	
	@Autowired
	private CitizenRepo repo;
	
	@Autowired
	private ExcelGenerator generate;
	
	@Autowired
	private PdfGenerator g;

	@Autowired
	private EmailUtils utils;
	
	@Override
	public List<String> getPlanName() {
		// TODO Auto-generated method stub
		return repo.getPlanName();
	}

	@Override
	public List<String> getPlanStatus() {
		// TODO Auto-generated method stub
		return repo.getPlanStatus();
	}

	@Override
	public List<CitizenPlan> getCitizenPlans(SearchRequest req) {
		
			CitizenPlan plan = new CitizenPlan();
		
			if(req.getPlanName()!=null && !req.getPlanName().isEmpty()) {
				plan.setPlanName(req.getPlanName());
			}
			
			if(req.getPlanStatus()!=null && !req.getPlanStatus().isEmpty()) {
				plan.setPlanStatus(req.getPlanStatus());
			}
			
			if(req.getGender()!=null && !req.getGender().isEmpty()) {
				plan.setGender(req.getGender());
			}
			
			if(req.getStartDate()!=null && !req.getStartDate().isEmpty()) {
		        LocalDate localDate = LocalDate.parse(req.getStartDate());
				plan.setStartDate(localDate);
			}
			
			if(req.getEndDate()!=null && !req.getEndDate().isEmpty()) {
				LocalDate localDate = LocalDate.parse(req.getEndDate());
				
				plan.setEndDate(localDate);
			}
			
					
			
		return repo.findAll(Example.of(plan));
	}

	@Override
	public boolean exportPdf(HttpServletResponse response) throws Exception{

		List<CitizenPlan> plan = repo.findAll();
		File f = new File("plans.pdf");
		
		g.pdfGenerator(response, plan, f);
		String subject = "Test msg";
		String body="<h1>Hello</h1>";
		String to = "vtu21484@veltech.edu.in";
		
		utils.sendMail(subject, body, to, f);
			f.delete();

		
		return false;
	}

	@Override
	public boolean exportExcel(HttpServletResponse response) throws Exception{
		
	List<CitizenPlan> plan = repo.findAll();	
	File f = new File("plans.xls");
	
	generate.excelGenerator(response, plan, f);
	
	String subject = "Test msg";
	String body="<h1>Hello</h1>";
	String to = "vtu21484@veltech.edu.in";
	
	utils.sendMail(subject, body, to, f);
		f.delete();
		return true;
	}

}
