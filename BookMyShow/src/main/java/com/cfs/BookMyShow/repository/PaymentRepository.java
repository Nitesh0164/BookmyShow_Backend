package com.cfs.BookMyShow.repository;

import com.cfs.BookMyShow.model.Booking;
import com.cfs.BookMyShow.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {

   Optional<Payment> findByTransactionId(String transactionId);

}
