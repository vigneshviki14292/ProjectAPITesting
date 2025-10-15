package com.listflightpage2.pojo;

import java.util.ArrayList;

public class page2 {

	 public int page;
	    public int per_page;
	    public int total;
	    public int total_pages;
	    public ArrayList<DetailsPage2> data;
	    public SupportPage2 support;
		
	    public int getPage() {
			return page;
		}
		public void setPage(int page) {
			this.page = page;
		}
		public int getPer_page() {
			return per_page;
		}
		public void setPer_page(int per_page) {
			this.per_page = per_page;
		}
		public int getTotal() {
			return total;
		}
		public void setTotal(int total) {
			this.total = total;
		}
		public int getTotal_pages() {
			return total_pages;
		}
		public void setTotal_pages(int total_pages) {
			this.total_pages = total_pages;
		}
		public ArrayList<DetailsPage2> getData() {
			return data;
		}
		public void setData(ArrayList<DetailsPage2> data) {
			this.data = data;
		}
		public SupportPage2 getSupport() {
			return support;
		}
		public void setSupport(SupportPage2 support) {
			this.support = support;
		}
	    
}
