package com.flightreservation.repository;

import com.flightreservation.entity.Passenger;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    Optional<Passenger> findByUser_Id(Long userİd);

    boolean existsByUser_Id(Long userİd);
}
