package micro.springreactive.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record UserResponse(
        String firstName,
        String lastName,
        String email,
        Integer age,
        LocalDateTime createdAt,
        LocalDateTime updateAt
) {}
