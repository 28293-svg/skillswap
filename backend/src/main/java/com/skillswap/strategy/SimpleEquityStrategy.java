package com.skillswap.strategy;

import org.springframework.stereotype.Component;

@Component("simpleStrategy")
public class SimpleEquityStrategy implements TradeEquityStrategy {
    @Override
    public double calculateEquity(String skill1, String skill2, int hours1, int hours2) {
        return hours1 - hours2;
    }
}