package in.demo.runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.demo.entity.CitizenPlan;
import in.demo.repo.CitizenRepo;

@Component
public class RunnerClass implements ApplicationRunner {

	@Autowired
	private CitizenRepo repo;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
	
		repo.deleteAll();
		
		
		CitizenPlan p1 = new CitizenPlan();
		p1.setName("Rajiv");
		p1.setGender("Male");
		p1.setPlanName("Medical");
		p1.setPlanStatus("Approved");
		p1.setBenifitAmt(5000.00);
		p1.setStartDate(LocalDate.now());
		p1.setEndDate(LocalDate.now().plusMonths(6));
		
		CitizenPlan p2 = new CitizenPlan();
		p2.setName("Raju");
		p2.setGender("Male");
		p2.setPlanName("Food");
		p2.setPlanStatus("Denied");
		p2.setDenialReason("Employee");
		
		CitizenPlan p3 = new CitizenPlan();	
		p3.setName("john");
		p3.setGender("Male");
		p3.setPlanName("Cash");
		p3.setPlanStatus("Approved");
		p3.setBenifitAmt(6000.00);
		p3.setStartDate(LocalDate.now());
		p3.setEndDate(LocalDate.now().plusMonths(6));
		
		CitizenPlan p4 = new CitizenPlan();	
		p4.setName("Raja");
		p4.setGender("Male");
		p4.setPlanName("Cash");
		p4.setPlanStatus("Denied");
		p4.setDenialReason("Employee");
		
		CitizenPlan p5 = new CitizenPlan();	
		p5.setName("Sita");
		p5.setGender("Female");
		p5.setPlanName("Food");
		p5.setPlanStatus("Approved");
		p5.setBenifitAmt(10000.00);
		p5.setStartDate(LocalDate.now());
		p5.setEndDate(LocalDate.now().plusMonths(6));
		
		CitizenPlan p6 = new CitizenPlan();	
		p6.setName("Gita");
		p6.setGender("Female");
		p6.setPlanName("Food");
		p6.setPlanStatus("Denied");
		p6.setDenialReason("Employee");
		
		List<CitizenPlan> list = Arrays.asList(p1, p2, p3, p4, p5, p6);
		
		repo.saveAll(list);
	}
}
