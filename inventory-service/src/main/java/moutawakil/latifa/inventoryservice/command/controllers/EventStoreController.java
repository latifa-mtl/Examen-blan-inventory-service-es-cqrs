package moutawakil.latifa.inventoryservice.command.controllers;

import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class EventStoreController {

    private final EventStore eventStore;

    public EventStoreController(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    @GetMapping("/commands/events/{aggregateId}")
    public List<Map<String, Object>> events(@PathVariable String aggregateId) {
        return eventStore.readEvents(aggregateId)
                .asStream()
                .map(event -> Map.<String, Object>of(
                        "sequenceNumber", event.getSequenceNumber(),
                        "type", event.getPayloadType().getSimpleName(),
                        "timestamp", event.getTimestamp().toString(),
                        "payload", event.getPayload()))
                .toList();
    }
}
