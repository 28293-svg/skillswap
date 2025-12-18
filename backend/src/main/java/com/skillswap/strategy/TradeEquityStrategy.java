package com.skillswap.strategy;

public interface TradeEquityStrategy {
    double calculateEquity(String skill1, String skill2, int hours1, int hours2);
}