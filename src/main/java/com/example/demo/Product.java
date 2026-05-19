package com.example.demo;

public class Product {

	private String date;
	private String name;
	private int num;
	private String content;

	Product(String date, String name, int num, String content) {
		this.date = date;
		this.name = name;
		this.num = num;
		this.content = content;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

}