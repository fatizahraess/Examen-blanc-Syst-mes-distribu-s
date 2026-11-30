package net.essadiki.common.dtos;

public record CustomerResponseDTO(
        String id,
        String name,
        String address,
        String email,
        String phone
) {}