package com.sw1ssyy.timeattack.dto;

import com.sw1ssyy.timeattack.model.LapTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LapTimeDTO
{
    private Integer id;
    private LocalDate dateCreated;
    private String userName;
    private long lapTime;
    private String formattedLapTime;

    public static LapTimeDTO from(LapTime lapTime)
    {
        return LapTimeDTO.builder()
                .id(lapTime.getId())
                .dateCreated(lapTime.getDateCreated())
                .userName(lapTime.getUserName())
                .lapTime(lapTime.getLapTime())
                .formattedLapTime(format(lapTime.getLapTime()))
                .build();
    }

    static String format(long laptime)
    {
        return String.format("%d:%02d.%03d", laptime / 60000, (laptime / 1000) % 60, laptime % 1000);
    }
}

