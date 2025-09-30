package in.demo.controller;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.demo.binding.SearchRequest;
import in.demo.service.RequestSearch;
import jakarta.servlet.http.HttpServletResponse;
@Controller
public class SearchController {

	@Autowired
	private RequestSearch search;
	
	@GetMapping("/pdf")
	public void exportPdf(HttpServletResponse response) throws Exception{
		
		response.setContentType("application/pdf");
		response.addHeader("Content-Disposition", "attachment; filename=plans.pdf");
		search.exportPdf(response);
	}
	
	
	
	@GetMapping("/excel")
	public void exportExcel(HttpServletResponse response) throws Exception{
		
		response.setContentType("application/octet-stream");
		response.addHeader("Content-Disposition", "attachment; filename=plans.xls");
		search.exportExcel(response);
	}
	
	
	@PostMapping("/search")
	public String SearchHandler(SearchRequest req, Model model) {
		extracted(model);
		model.addAttribute("plans",search.getCitizenPlans(req));
		
		model.addAttribute("search", req);
		System.out.println("From Post class :: "+req);
		
		return "index";
	}


	
	
	@GetMapping("/")
	public String IndexLoader(Model model) {
		
		extracted(model);
		
		SearchRequest req = new SearchRequest();
		
		model.addAttribute("search", req);
		System.out.println("FRom Get method ::  " + req);
		
		return "index";
	}

	private void extracted(Model model) {
		model.addAttribute("planName", search.getPlanName());
		model.addAttribute("planStatus", search.getPlanStatus());
		
		System.out.println("FRom extrated method ::  " + search.getPlanName());
		System.out.println("FRom extrated method ::  " + search.getPlanStatus());
	}

}
