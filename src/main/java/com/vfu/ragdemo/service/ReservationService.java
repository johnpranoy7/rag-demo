package com.vfu.ragdemo.service;

import com.vfu.ragdemo.model.Reservation;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ReservationService {

    public Reservation validate(
            String id, String lastName) {

        // MOCK – later replaced by Streamline API
        if (!"12345".equals(id))
            return null;

        Reservation r = new Reservation();
        r.setId(id);
        r.setLastName(lastName);
        r.setPropertyName("Sea Breeze Condo");
        r.setCheckIn(LocalDate.now().plusDays(5));
        r.setCheckOut(LocalDate.now().plusDays(10));

        return r;
    }
}
