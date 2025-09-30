package in.demo.util;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;

import in.demo.entity.CitizenPlan;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ExcelGenerator {

	public void excelGenerator(HttpServletResponse response, List<CitizenPlan> plan, File f) throws Exception {

		
		Workbook workbook = new HSSFWorkbook();
		
		Sheet sheet = workbook.createSheet("plans");
		
		Row HeaderRow = sheet.createRow(0);
				HeaderRow.createCell(0).setCellValue("ID");
				HeaderRow.createCell(1).setCellValue("Name");
				HeaderRow.createCell(2).setCellValue("Gender");
				HeaderRow.createCell(3).setCellValue("Plan Name");
				HeaderRow.createCell(4).setCellValue("Plan Status");
				HeaderRow.createCell(5).setCellValue("Denial Reason");
				HeaderRow.createCell(6).setCellValue("Start Date");
				HeaderRow.createCell(7).setCellValue("End Date");
				HeaderRow.createCell(8).setCellValue("Benifit Amt");

				int dataRowIndex=1;
				
				for(CitizenPlan plans : plan) {
				Row DataRow = sheet.createRow(dataRowIndex);
				DataRow.createCell(0).setCellValue(plans.getId());
				DataRow.createCell(1).setCellValue(plans.getName());
				DataRow.createCell(2).setCellValue(plans.getGender());
				DataRow.createCell(3).setCellValue(plans.getPlanName());
				DataRow.createCell(4).setCellValue(plans.getPlanStatus());
				if(null!=plans.getDenialReason()) {
					DataRow.createCell(5).setCellValue(plans.getDenialReason());					
				}else {
					DataRow.createCell(5).setCellValue("N/A");
				}
				if(null!=plans.getStartDate()) {
					DataRow.createCell(6).setCellValue(plans.getStartDate());					
				}else {
					DataRow.createCell(6).setCellValue("N/A");
				}
				if(null!=plans.getEndDate()) {
					DataRow.createCell(7).setCellValue(plans.getEndDate());					
				}else {
					DataRow.createCell(7).setCellValue("N/A");
				}
				if(null!=plans.getBenifitAmt()) {
					DataRow.createCell(8).setCellValue(plans.getBenifitAmt());					
				}else {
					DataRow.createCell(8).setCellValue("N/A");
				}
				dataRowIndex ++;
			}
				
				FileOutputStream fos = new FileOutputStream(f);
				workbook.write(fos);
				fos.close();
				
				ServletOutputStream outputStream = response.getOutputStream();
				workbook.write(outputStream);
				workbook.close();


	}
}
