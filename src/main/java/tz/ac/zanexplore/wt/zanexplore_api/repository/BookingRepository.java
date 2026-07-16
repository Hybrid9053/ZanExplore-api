package tz.ac.zanexplore.wt.zanexplore_api.repository;

import tz.ac.zanexplore.wt.zanexplore_api.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
}
