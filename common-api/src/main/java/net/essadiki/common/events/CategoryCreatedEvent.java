package net.essadiki.common.events;

public record CategoryCreatedEvent(
        String id,
        String name,
        String description
) {}