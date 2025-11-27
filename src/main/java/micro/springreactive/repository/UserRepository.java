package micro.springreactive.repository;

import micro.springreactive.model.User;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface UserRepository extends ReactiveMongoRepository<User, String> {

    Flux<User> findByFirstName(String firstName);

    Flux<User> findByLastName(String lastName);

    Mono<User> findByEmail(String email);

    Flux<User> findByAgeGreaterThan(Integer age);

    Flux<User> findByAgeBetween(Integer minAge, Integer maxAge);

    Mono<Boolean> existsByEmail(String email); // <-- FIXED
}

