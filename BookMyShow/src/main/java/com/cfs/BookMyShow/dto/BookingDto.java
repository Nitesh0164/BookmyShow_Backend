package com.cfs.BookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {
    //ham dto bna rhe h kyonki ham apni entity ko service layer me nhi rkhna chahte
    //i dont want to take enities to the service layer so we can make dto
    //entities ko db k andr rkhnege
    private long id;
    private String bookingNumber;
    private LocalDateTime bookingTime;
    protected UserDto user;
    private ShowDto show;
    private String status;
    private double totalAmount;
    private List<ShowSeatDto> seats;
    private PaymentDto payment;
}
