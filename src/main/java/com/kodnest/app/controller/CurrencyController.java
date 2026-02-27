package com.kodnest.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kodnest.app.service.CurrencyService;

@Controller
public class CurrencyController {
	
	CurrencyService currencyService;
	
	public CurrencyController(CurrencyService currencyService) {
		super();
		this.currencyService = currencyService;
	}

	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@PostMapping("/calculate")
	public String doCalculation(@RequestParam double amount, @RequestParam String fromCurrency, @RequestParam String toCurrency, Model m) {
		double result = currencyService.convert(amount, fromCurrency, toCurrency);
		
		m.addAttribute("finalAmount", result);
		m.addAttribute("from", fromCurrency);
		m.addAttribute("to", toCurrency);
	
		return "index";
	}
}
