package com.page1write.pojo;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Page1 {
	
	private int page;
	private int per_page;
	private int total;
	private int total_pages;
	private ArrayList<DataPage1> data;
	private SupportPage1 support;
}
