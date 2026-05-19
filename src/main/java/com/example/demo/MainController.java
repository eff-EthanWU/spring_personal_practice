package com.example.demo;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

	ArrayList<Product> list = new ArrayList<Product>();

	@GetMapping("/")
	public String intial() {
		return "main";
	}

	@PostMapping("/")
	public String check(
			@RequestParam int id) {
		switch (id) {

		case 202604:
			return "register";
		default:
			return "index";

		}

	}

	@GetMapping("/index")
	public String index() {
		return "index";
	}

	@PostMapping("/index")
	public String register(
			@RequestParam(defaultValue = "None") String name,
			@RequestParam(defaultValue = "2000-01-01") String date,
			@RequestParam(defaultValue = "0") int num,
			@RequestParam(defaultValue = "") String content,
			Model model) {

		Product p = new Product(date, name, num, content);

		model.addAttribute("p", p);

		list.add(p);

		return "index";
	}

	@GetMapping("/record")
	public String record(Model model) {

		model.addAttribute("list", list);

		return "register";
	}

	@GetMapping("/Selection")
	public String select(
			@RequestParam int recode, Model model) {

		switch (recode) {

		case 1:
			return "index";

		case 2:
			list.removeLast();
			return "register";

		default:
			return "register";

		}
	}

}
