package micro.springreactive.service;

import micro.springreactive.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Flux<Product> getAllProducts();
    Mono<Product> getProductById(String id);
    Mono<Product> createProduct(Product product);
    Flux<Product> searchProducts(String name);
}
