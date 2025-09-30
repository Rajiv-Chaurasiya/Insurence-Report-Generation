package in.demo.service;

import java.util.List;

import in.demo.binding.SearchRequest;
import in.demo.entity.CitizenPlan;
import jakarta.servlet.http.HttpServletResponse;

public interface RequestSearch {

	public List<String> getPlanName();
	public List<String> getPlanStatus();
	public List<CitizenPlan> getCitizenPlans(SearchRequest request);
	public boolean exportPdf(HttpServletResponse response) throws Exception;
	public boolean exportExcel (HttpServletResponse response)throws Exception;
}
