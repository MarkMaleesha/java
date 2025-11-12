package com.lottery.repository;

import com.lottery.entity.LotteryResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LotteryResultRepository extends JpaRepository<LotteryResult, Long> {
    
    List<LotteryResult> findByLotteryName(String lotteryName);
    
    List<LotteryResult> findByLotteryNameAndDrawDateOrderByDrawDateDesc(String lotteryName, String drawDate);
    
    List<LotteryResult> findAllByOrderByDrawDateDesc();
}
