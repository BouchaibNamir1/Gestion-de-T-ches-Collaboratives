package fr.mbds.userservice.Mappers;


import fr.mbds.userservice.Dtos.UserDTO;
import fr.mbds.userservice.Dtos.UserResponseDTO;
import fr.mbds.userservice.Entities.UserService;

import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserService toEntity(UserDTO dto) {
        if (dto == null) return null;

        return UserService.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .build();
    }

    public static UserResponseDTO toResponseDTO(UserService entity) {
        if (entity == null) return null;

        return UserResponseDTO.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .email(entity.getEmail())
                .build();
    }

    public static List<UserResponseDTO> toResponseDTOList(List<UserService> entities) {
        return entities.stream()
                .map(UserMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}

