package com.lottery.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lottery_results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LotteryResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lottery_name", nullable = false)
    private String lotteryName; // Jayoda or Jovisetha

    @Column(name = "draw_date", nullable = false)
    private String drawDate;

    @Column(name = "numbers", columnDefinition = "TEXT")
    private String numbers; // Comma-separated numbers

    @Column(name = "bonus_number")
    private String bonusNumber;

    @Column(name = "venue")
    private String venue;

    @Column(name = "first_prize")
    private String firstPrize;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at")
    private Long updatedAt = System.currentTimeMillis();
}
