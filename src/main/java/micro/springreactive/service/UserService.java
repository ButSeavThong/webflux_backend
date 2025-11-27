package micro.springreactive.service;

import micro.springreactive.dto.CreateUserRequest;
import micro.springreactive.dto.UserResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {

    Mono<UserResponse> createUser(CreateUserRequest createUserRequest);
    Flux<UserResponse> findAll();

}
