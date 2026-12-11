package com.sw1ssyy.timeattack.controller;

import com.sw1ssyy.timeattack.dto.LapTimeDTO;
import com.sw1ssyy.timeattack.service.LapTimeService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
public class LapTimeController
{
    private final LapTimeService lapTimeService;

    public LapTimeController(LapTimeService lapTimeService)
    {
        this.lapTimeService = lapTimeService;
    }

    @GetMapping("/results")
    public List<LapTimeDTO> GetLapTimes()
    {
        return lapTimeService.findAll();
    }

    @PostMapping("/finish/{username}/{laptime}")
    public LapTimeDTO SetLapTime(@PathVariable @NotBlank String username, @PathVariable @Positive long laptime)
    {
        return lapTimeService.SaveLapTime(username, laptime);
    }

    @GetMapping("/result/{username}")
    public ResponseEntity<LapTimeDTO> GetBestLapTime(@PathVariable String username)
    {
        return ResponseEntity.of(lapTimeService.findBestLap(username));
    }
}
