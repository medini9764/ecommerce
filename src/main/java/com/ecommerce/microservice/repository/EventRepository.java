package com.ecommerce.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.microservice.model.Event;

public interface EventRepository  extends  JpaRepository <Event,Long>{
}
