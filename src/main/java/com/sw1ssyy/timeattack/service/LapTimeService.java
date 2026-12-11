package com.sw1ssyy.timeattack.service;

import com.sw1ssyy.timeattack.dto.LapTimeDTO;
import com.sw1ssyy.timeattack.model.LapTime;
import com.sw1ssyy.timeattack.repository.LapTimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LapTimeService
{
    private final LapTimeRepository lapTimeRepository;

    public LapTimeService(LapTimeRepository lapTimeRepository)
    {
        this.lapTimeRepository = lapTimeRepository;
    }

    @Transactional
    public LapTimeDTO SaveLapTime(String username, long laptime)
    {
        LapTime saved = lapTimeRepository.save(new LapTime(LocalDate.now(), username, laptime));
        return LapTimeDTO.from(saved);
    }

    @Transactional(readOnly = true)
    public List<LapTimeDTO> findAll()
    {
        return lapTimeRepository.findAll().stream().map(LapTimeDTO::from).toList();
    }

    @Transactional(readOnly = true)
    public Optional<LapTimeDTO> findBestLap(String username)
    {
        return Optional.ofNullable(lapTimeRepository.findTopByUserNameOrderByLapTimeAsc(username))
                .map(LapTimeDTO::from);
    }
}
