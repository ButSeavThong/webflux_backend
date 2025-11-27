package micro.springreactive.dto;


public record CreateUserRequest(
        String firstName,
        String lastName,
        String email,
        Integer age
) {
}
