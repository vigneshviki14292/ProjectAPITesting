package com.listflightpage1.pojo;

import java.util.ArrayList;

public class Page1 {
	
	private int page;
	private int per_page;
	private int total;
	private int total_pages;
	private ArrayList<Details> data;
	private Support support;
	
	public int getPage() {
		return page;
	}
	public int getPer_page() {
		return per_page;
	}
	public int getTotal() {
		return total;
	}
	public int getTotal_pages() {
		return total_pages;
	}
	public ArrayList<Details> getData() {
		return data;
	}
	public void setData(ArrayList<Details> data) {
		this.data = data;
	}
	public Support getSupport() {
		return support;
	}
	public void setSupport(Support support) {
		this.support = support;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public void setPer_page(int per_page) {
		this.per_page = per_page;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public void setTotal_pages(int total_pages) {
		this.total_pages = total_pages;
	}
	
	
	
	
}
