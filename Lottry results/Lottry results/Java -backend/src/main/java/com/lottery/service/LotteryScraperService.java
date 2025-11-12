package com.lottery.service;

import com.lottery.entity.LotteryResult;
import com.lottery.repository.LotteryResultRepository;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.*;

@Service
public class LotteryScraperService {

    @Autowired
    private LotteryResultRepository lotteryResultRepository;

    private static final String JAYODA_URL = "https://www.jayoda.com"; // Replace with actual URL
    private static final String JOVISETHA_URL = "https://www.jovisetha.com"; // Replace with actual URL

    /**
     * Scrape Jayoda lottery results
     */
    public void scrapeJayodaResults() throws IOException {
        System.out.println("[v0] Starting Jayoda scrape...");
        
        Document doc = Jsoup.connect(JAYODA_URL)
                .userAgent("Mozilla/5.0")
                .timeout(10000)
                .get();

        // Parse results based on actual HTML structure
        Elements resultRows = doc.select("div.lottery-result, tr.result-row"); // Adjust selector
        
        for (Element row : resultRows) {
            try {
                String drawDate = row.select("span.date, td.date").text();
                String numbers = row.select("span.numbers, td.numbers").text();
                String bonus = row.select("span.bonus, td.bonus").text();
                String venue = row.select("span.venue, td.venue").text();
                String prize = row.select("span.prize, td.prize").text();

                if (!drawDate.isEmpty() && !numbers.isEmpty()) {
                    LotteryResult result = new LotteryResult();
                    result.setLotteryName("Jayoda");
                    result.setDrawDate(drawDate);
                    result.setNumbers(numbers);
                    result.setBonusNumber(bonus);
                    result.setVenue(venue);
                    result.setFirstPrize(prize);

                    lotteryResultRepository.save(result);
                    System.out.println("[v0] Saved Jayoda result: " + drawDate);
                }
            } catch (Exception e) {
                System.err.println("[v0] Error parsing Jayoda row: " + e.getMessage());
            }
        }
    }

    /**
     * Scrape Jovisetha lottery results
     */
    public void scrapeJovishethaResults() throws IOException {
        System.out.println("[v0] Starting Jovisetha scrape...");
        
        Document doc = Jsoup.connect(JOVISETHA_URL)
                .userAgent("Mozilla/5.0")
                .timeout(10000)
                .get();

        Elements resultRows = doc.select("div.lottery-result, tr.result-row");
        
        for (Element row : resultRows) {
            try {
                String drawDate = row.select("span.date, td.date").text();
                String numbers = row.select("span.numbers, td.numbers").text();
                String bonus = row.select("span.bonus, td.bonus").text();
                String venue = row.select("span.venue, td.venue").text();
                String prize = row.select("span.prize, td.prize").text();

                if (!drawDate.isEmpty() && !numbers.isEmpty()) {
                    LotteryResult result = new LotteryResult();
                    result.setLotteryName("Jovisetha");
                    result.setDrawDate(drawDate);
                    result.setNumbers(numbers);
                    result.setBonusNumber(bonus);
                    result.setVenue(venue);
                    result.setFirstPrize(prize);

                    lotteryResultRepository.save(result);
                    System.out.println("[v0] Saved Jovisetha result: " + drawDate);
                }
            } catch (Exception e) {
                System.err.println("[v0] Error parsing Jovisetha row: " + e.getMessage());
            }
        }
    }

    /**
     * Get all results for a specific lottery
     */
    public List<LotteryResult> getResultsByLottery(String lotteryName) {
        System.out.println("[v0] Fetching results for: " + lotteryName);
        return lotteryResultRepository.findByLotteryName(lotteryName);
    }

    /**
     * Get all results sorted by date
     */
    public List<LotteryResult> getAllResults() {
        return lotteryResultRepository.findAllByOrderByDrawDateDesc();
    }
}
