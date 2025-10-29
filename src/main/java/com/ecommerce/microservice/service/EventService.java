package com.ecommerce.microservice.service;

import com.ecommerce.microservice.model.Event;
import com.ecommerce.microservice.model.EventSchedule;
import com.ecommerce.microservice.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public  Event create(Event event){
        return eventRepository.save(event);
    }

    public Event update(Long id, Event eventDetails){
        Event event = eventRepository.findById(id).orElseThrow();
        event.setTitle(eventDetails.getTitle());
        event.setDescription(eventDetails.getDescription());
        event.setDefaultCapacity(eventDetails.getDefaultCapacity());
        event.setDefaultPrice(eventDetails.getDefaultPrice());
        event.setCurrency(eventDetails.getCurrency());
        event.setActive(eventDetails.getActive());
        return eventRepository.save(event);
    }

    public void delete(Long id) {
        eventRepository.deleteById(id);
    }

    public List<Event> findAll() {
        return eventRepository.findAll();
    }
}
