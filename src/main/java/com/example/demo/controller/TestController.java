package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.service.*;

import com.example.demo.entity.Category;

@Controller
public class TestController {
	@Autowired
	private CategoryService categoryService;

	@GetMapping("/test")
	public String list(Model model, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(required = false) String keyword) {

		Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
		Page<Category> categories = categoryService.findAll(keyword, pageable);

		model.addAttribute("categories", categories);
		model.addAttribute("currentPage", page);
		model.addAttribute("size", size);
		model.addAttribute("keyword", keyword == null ? "" : keyword);

		return "list"; // Spring Boot sẽ tìm list.html trong templates/
	}

}