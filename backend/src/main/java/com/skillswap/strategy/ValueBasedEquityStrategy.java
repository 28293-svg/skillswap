package com.skillswap.strategy;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component("valueBasedStrategy")
public class ValueBasedEquityStrategy implements TradeEquityStrategy {
    
    private Map<String, Integer> skillValues;
    
    public ValueBasedEquityStrategy() {
        skillValues = new HashMap<>();
        skillValues.put("Programming", 50);
        skillValues.put("Design", 40);
        skillValues.put("Teaching", 35);
        skillValues.put("Writing", 30);
        skillValues.put("Consulting", 45);
        skillValues.put("Cooking", 25);
        skillValues.put("Fitness", 30);
    }
    
    @Override
    public double calculateEquity(String skill1, String skill2, int hours1, int hours2) {
        int value1 = skillValues.getOrDefault(skill1, 25);
        int value2 = skillValues.getOrDefault(skill2, 25);
        
        return (value1 * hours1) - (value2 * hours2);
    }
}