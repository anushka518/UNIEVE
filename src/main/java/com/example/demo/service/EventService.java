package com.example.demo.service;

import com.example.demo.entity.Event;
import com.example.demo.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id).orElse(null);
    }

    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
    public Event updateEvent(Long id, Event updatedEvent) {

    Event existingEvent = eventRepository.findById(id).orElse(null);

    if (existingEvent == null) {
        return null;
    }

    existingEvent.setEventName(updatedEvent.getEventName());
    existingEvent.setDescription(updatedEvent.getDescription());
    existingEvent.setEventDate(updatedEvent.getEventDate());
    existingEvent.setVenue(updatedEvent.getVenue());
    existingEvent.setCapacity(updatedEvent.getCapacity());

    return eventRepository.save(existingEvent);
}
}
