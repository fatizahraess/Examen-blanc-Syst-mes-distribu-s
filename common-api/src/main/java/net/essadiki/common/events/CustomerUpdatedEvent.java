package net.essadiki.common.events;

public record CustomerUpdatedEvent(
        String id,
        String name,
        String address,
        String email,
        String phone
) {}