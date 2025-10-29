package com.ecommerce.microservice.controller;

import com.ecommerce.microservice.service.EventService;
import com.ecommerce.microservice.model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService){
        this.eventService = eventService;
    }

    @PostMapping("/create")
    public Event create(@RequestBody Event event){
        return eventService.create(event);
    }

    @PutMapping("/{id}")
    public Event update(@PathVariable Long id, @RequestBody Event eventDetails){
        return eventService.update(id, eventDetails);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        eventService.delete(id);
    }

    @GetMapping
    public List<Event> findAll(){
        return eventService.findAll();
    }
}
