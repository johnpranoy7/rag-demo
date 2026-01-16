package com.vfu.ragdemo.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Reservation {
    private String id;
    private String lastName;
    private String propertyName;
    private LocalDate checkIn;
    private LocalDate checkOut;
}

