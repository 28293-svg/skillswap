package com.skillswap.controller;

import com.skillswap.model.Trade;
import com.skillswap.repository.TradeRepository;
import com.skillswap.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/trades")
@CrossOrigin(origins = "*")
public class TradeController {
    
    @Autowired
    private TradeRepository tradeRepository;
    
    @Autowired
    private TradeService tradeService;
    
    @PostMapping
    public Trade createTrade(@RequestBody Trade trade) {
        return tradeRepository.save(trade);
    }
    
    @GetMapping
    public List<Trade> getAllTrades() {
        return tradeRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Trade getTradeById(@PathVariable UUID id) {
        return tradeRepository.findById(id).orElse(null);
    }
    
    @PostMapping("/{id}/accept")
    public Trade acceptTrade(@PathVariable UUID id) {
        Trade trade = tradeRepository.findById(id).orElse(null);
        if (trade != null) {
            trade.setStatus("ACCEPTED");
            tradeRepository.save(trade);
        }
        return trade;
    }
    
    @PostMapping("/{id}/complete")
    public Trade completeTrade(@PathVariable UUID id) {
        Trade trade = tradeRepository.findById(id).orElse(null);
        if (trade != null) {
            trade.setStatus("COMPLETED");
            tradeRepository.save(trade);
        }
        return trade;
    }
    
    @GetMapping("/evaluate")
    public Map<String, Object> evaluateTrade(
            @RequestParam String skill1,
            @RequestParam String skill2,
            @RequestParam int hours1,
            @RequestParam int hours2) {
        
        return tradeService.evaluateTrade(skill1, skill2, hours1, hours2);
    }
}