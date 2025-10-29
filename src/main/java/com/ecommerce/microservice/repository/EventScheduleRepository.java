package com.ecommerce.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.microservice.model.EventSchedule;

public interface EventScheduleRepository extends JpaRepository<EventSchedule,Long>{
}
