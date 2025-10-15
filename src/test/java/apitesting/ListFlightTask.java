package apitesting;

import java.io.File;
import java.util.ArrayList;

import com.listflightpage1.pojo.Details;
import com.listflightpage1.pojo.Page1;
import com.listflightpage1.pojo.Support;
import com.listflightpage2.pojo.DetailsPage2;
import com.listflightpage2.pojo.SupportPage2;
import com.listflightpage2.pojo.page2;

import tools.jackson.databind.ObjectMapper;

public class ListFlightTask {
	public static void main(String[] args) {
	
		ObjectMapper oMapper=new ObjectMapper();
		
		Page1 page1 = oMapper.readValue(new File("C:\\Users\\LENOVO\\eclipse-workspace\\APItesting\\src\\test\\resources\\listflightspage1.json"),
				Page1.class);
		System.out.println("*---------------------PAGE-1------------------------------*");
		System.out.println(page1.getPage());
		System.out.println(page1.getPer_page());
		System.out.println(page1.getTotal());
		System.out.println(page1.getTotal_pages());
		
		ArrayList<Details> data = page1.getData();
		for (Details details : data) {
			System.out.println("#------------------------data--------------------------------#");
			System.out.println(details.getId());
			System.out.println(details.getFlightName());
			System.out.println(details.getCountry());
			System.out.println(details.getDestinations());
			System.out.println(details.getURL());	
		}
		System.out.println("#------------------------SUPPORT--------------------------------#");
		
		Support support = page1.getSupport();
		System.out.println(support.getUrl());
		System.out.println(support.getText());	
		
		System.out.println("*---------------------PAGE-1 END------------------------------*");
		
		page2 page2 = oMapper.readValue(new File("C:\\Users\\LENOVO\\eclipse-workspace\\APItesting\\src\\test\\resources\\listflightspage2.json"),
				page2.class);
		
		System.out.println("*---------------------PAGE-2------------------------------*");
		System.out.println(page2.getPage());
		System.out.println(page2.getPer_page());
		System.out.println(page2.getTotal());
		System.out.println(page2.getTotal_pages());
		
		ArrayList<DetailsPage2> data2 = page2.getData();
		for (DetailsPage2 detailsPage2 : data2) {
			System.out.println("#------------------------data--------------------------------#");
			System.out.println(detailsPage2.getId());
			System.out.println(detailsPage2.getFlightName());
			System.out.println(detailsPage2.getCountry());
			System.out.println(detailsPage2.getDestinations());
			System.out.println(detailsPage2.getURL());
		}
		System.out.println("#------------------------SUPPORT--------------------------------#");
		
		SupportPage2 support2 = page2.getSupport();
		System.out.println(support2.getUrl());
		System.out.println(support2.getText());
		System.out.println("*---------------------PAGE-2 END------------------------------*");
	}
}
