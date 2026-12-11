package com.sw1ssyy.timeattack.repository;

import com.sw1ssyy.timeattack.model.LapTime;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Lap Time Repo
 */
public interface LapTimeRepository extends JpaRepository<LapTime, Integer>
{
    List<LapTime> findAll();

    LapTime findTopByUserNameOrderByLapTimeAsc(String userName);
}
