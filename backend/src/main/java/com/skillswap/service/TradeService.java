package com.skillswap.service;

import com.skillswap.strategy.TradeEquityStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class TradeService {
    
    @Autowired
    @Qualifier("valueBasedStrategy")
    private TradeEquityStrategy equityStrategy;
    
    public Map<String, Object> evaluateTrade(String skill1, String skill2, int hours1, int hours2) {
        double equity = equityStrategy.calculateEquity(skill1, skill2, hours1, hours2);
        boolean isFair = Math.abs(equity) <= 25;
        
        Map<String, Object> result = new HashMap<>();
        result.put("equityScore", equity);
        result.put("isFair", isFair);
        result.put("skill1", skill1);
        result.put("skill2", skill2);
        result.put("hours1", hours1);
        result.put("hours2", hours2);
        
        if (isFair) {
            result.put("message", "✅ Fair trade! Both parties get equal value.");
        } else if (equity > 0) {
            result.put("message", "⚠️ User 1 gives more value. Suggest: Reduce hours for " + skill1 + " or increase for " + skill2);
        } else {
            result.put("message", "⚠️ User 2 gives more value. Suggest: Increase hours for " + skill1 + " or reduce for " + skill2);
        }
        
        return result;
    }
}