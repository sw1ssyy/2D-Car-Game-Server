package com.sw1ssyy.timeattack.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class LapTime
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate dateCreated;
    private String userName;
    private long lapTime;

    public LapTime(LocalDate dateCreated, String userName, long lapTime)
    {
        this.dateCreated = dateCreated;
        this.userName = userName;
        this.lapTime = lapTime;
    }
}
