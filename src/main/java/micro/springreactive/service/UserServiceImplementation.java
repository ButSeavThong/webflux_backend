package micro.springreactive.service;

import lombok.RequiredArgsConstructor;
import micro.springreactive.dto.CreateUserRequest;
import micro.springreactive.dto.UserResponse;
import micro.springreactive.model.User;
import micro.springreactive.repository.UserRepository;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;

    @Override
    public Mono<UserResponse> createUser(CreateUserRequest request) {

        return userRepository.existsByEmail(request.email())
                .flatMap(exist -> {
                    if (exist) {
                        return Mono.error(new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists"));
                    }

                    // Create new user object
                    User newUser = new User();
                    newUser.setFirstName(request.firstName());
                    newUser.setLastName(request.lastName());
                    newUser.setEmail(request.email());
                    newUser.setAge(request.age());
                    newUser.setCreatedAt(LocalDateTime.now());
                    newUser.setUpdatedAt(LocalDateTime.now());

                    return userRepository.save(newUser);
                })
                .map(this::mapToResponse);
    }

    @Override
    public Flux<UserResponse> findAll() {
        Flux<User> user = userRepository.findAll();
        return user.map(this::mapToResponse);
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .age(user.getAge())
                .createdAt(user.getCreatedAt())
                .updateAt(user.getUpdatedAt())
                .build();
    }
}
