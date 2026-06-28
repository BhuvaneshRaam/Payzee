package com.hoodle.payzee.Repository;

import com.hoodle.payzee.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository <Payment, Long > {
}
