package micro.springreactive.dto;

public record UpdateUserRequest(
        String firstName,
        String lastName,
        String email,
        Integer age
) {
}
