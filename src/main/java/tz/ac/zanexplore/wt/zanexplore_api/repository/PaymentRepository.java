package tz.ac.zanexplore.wt.zanexplore_api.repository;

import tz.ac.zanexplore.wt.zanexplore_api.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}
