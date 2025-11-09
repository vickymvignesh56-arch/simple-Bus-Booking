package com.example.Bus_Booking.repository;

import com.example.Bus_Booking.entity.Booking;
import com.example.Bus_Booking.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus,Long> {
}
