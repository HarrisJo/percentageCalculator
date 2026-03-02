package com.harris.percentagecalculator.service;

import org.springframework.stereotype.Service;

@Service
public class Calculator {
    public String calculate(int m1, int m2, int m3) {
        int percent = ((m1 + m2 + m3) * 100) / 300;
        return percent + "%";
    }
}
