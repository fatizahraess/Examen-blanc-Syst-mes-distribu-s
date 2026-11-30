package net.essadiki.common.events;

public record CategoryUpdatedEvent(
        String id,
        String name,
        String description
) {}