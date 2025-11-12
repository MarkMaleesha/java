package com.lottery.controller;

import com.lottery.entity.LotteryResult;
import com.lottery.service.LotteryScraperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/lottery")
@CrossOrigin(origins = "*")
public class LotteryController {

    @Autowired
    private LotteryScraperService lotteryScraperService;

    /**
     * Scrape all lottery results
     */
    @PostMapping("/scrape")
    public ResponseEntity<Map<String, String>> scrapeAllResults() {
        try {
            lotteryScraperService.scrapeJayodaResults();
            lotteryScraperService.scrapeJovishethaResults();
            
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Scraping completed successfully");
            
            return ResponseEntity.ok(response);
        } catch (IOException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", "Scraping failed: " + e.getMessage());
            
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    /**
     * Scrape specific lottery
     */
    @PostMapping("/scrape/{lotteryName}")
    public ResponseEntity<Map<String, String>> scrapeSpecificLottery(@PathVariable String lotteryName) {
        try {
            if ("jayoda".equalsIgnoreCase(lotteryName)) {
                lotteryScraperService.scrapeJayodaResults();
            } else if ("jovisetha".equalsIgnoreCase(lotteryName)) {
                lotteryScraperService.scrapeJovishethaResults();
            }
            
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", lotteryName + " scraping completed");
            
            return ResponseEntity.ok(response);
        } catch (IOException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", "Scraping failed: " + e.getMessage());
            
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    /**
     * Get results by lottery name
     */
    @GetMapping("/results/{lotteryName}")
    public ResponseEntity<List<LotteryResult>> getResultsByLottery(@PathVariable String lotteryName) {
        List<LotteryResult> results = lotteryScraperService.getResultsByLottery(lotteryName);
        return ResponseEntity.ok(results);
    }

    /**
     * Get all results
     */
    @GetMapping("/results")
    public ResponseEntity<List<LotteryResult>> getAllResults() {
        List<LotteryResult> results = lotteryScraperService.getAllResults();
        return ResponseEntity.ok(results);
    }

    /**
     * Health check
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "up");
        response.put("service", "Lottery API");
        return ResponseEntity.ok(response);
    }
}
