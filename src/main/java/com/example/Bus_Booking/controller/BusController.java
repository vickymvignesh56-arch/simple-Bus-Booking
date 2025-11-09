package com.example.Bus_Booking.controller;

import com.example.Bus_Booking.entity.Booking;
import com.example.Bus_Booking.entity.Bus;
import com.example.Bus_Booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BusController {
    @Autowired
    private BookingRepository bookingRepository;

    @RequestMapping("/home")
    public ModelAndView homePage(){
        ModelAndView modelAndView =new ModelAndView("home");
        return modelAndView;
    }

    @RequestMapping("/showbus")
    public ModelAndView showBus(){
        ModelAndView modelAndView =new ModelAndView("showbus");
        return modelAndView;
    }

    @RequestMapping("/booking")
    public ModelAndView bookingBus() {
        ModelAndView modelAndView = new ModelAndView("booking");
        modelAndView.addObject("booking", new Booking());
        return modelAndView;
    }

    @PostMapping("/confirm")
    public ModelAndView confirmBus(@ModelAttribute Booking booking) {
        bookingRepository.save(booking);
        ModelAndView modelAndView = new ModelAndView("confirm");
        modelAndView.addObject("booking", booking);
        return modelAndView;
    }

}
