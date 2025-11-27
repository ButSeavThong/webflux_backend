package micro.springreactive.service;

import lombok.RequiredArgsConstructor;
import micro.springreactive.model.Product;
import micro.springreactive.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Flux<Product> getAllProducts() {
        return productRepository.findAll()
                .delayElements(java.time.Duration.ofMillis(100))
                .doOnNext(product -> System.out.println(product.getName()));
    }

    @Override
    public Mono<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> createProduct(Product product) {
        product.setCreatedAt(Instant.now());
        return productRepository.save(product);
    }

    @Override
    public Flux<Product> searchProducts(String name) {
        return productRepository.findAll().
                filter(product->product.getName().contains(name.toLowerCase()));
    }
}
