package net.essadiki.common.dtos;

public record CustomerRequestDTO(
        String name,
        String address,
        String email,
        String phone
) {}