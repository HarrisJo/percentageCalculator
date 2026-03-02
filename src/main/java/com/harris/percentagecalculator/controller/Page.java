package com.harris.percentagecalculator.controller;

import com.harris.percentagecalculator.service.Calculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Page {

    Calculator calculator;

    @Autowired
    public Page(Calculator calculator) {
        this.calculator = calculator;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @RequestMapping("/calculatePercentage")
    public String calculatePercentage(@RequestParam("name") String name, @RequestParam("marks1") int marks1, @RequestParam("marks2") int marks2, @RequestParam("marks3") int marks3,Model model) {
        String res = calculator.calculate(marks1, marks2, marks3);
        model.addAttribute("name", name);
        model.addAttribute("result", res);
        return "result";
    }
}
