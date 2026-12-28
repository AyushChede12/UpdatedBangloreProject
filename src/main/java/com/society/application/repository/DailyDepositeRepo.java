package com.society.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.society.application.model.DailyDeposite;

public interface DailyDepositeRepo
        extends JpaRepository<DailyDeposite, Long> {

}