//package com.example.store.service;
//
//import com.example.store.product.Product;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//
//
//@Service
//public class ProductService {
//
//    private final WebClient webClient = WebClient.create("https://fakestoreapi.com");
//
//    public Flux<Product> getAllProducts() {
//        return webClient.get()
//                .uri("/products")
//                .retrieve()
//                .bodyToFlux(Product.class);
//    }
//
//    public Mono<Product> getProductById(Long id) {
//        return webClient.get()
//                .uri("/products/{id}", id)
//                .retrieve()
//                .bodyToMono(Product.class);
//    }
//
//    public Flux<Product> getProductsByCategory(String category) {
//        return webClient.get()
//                .uri("/products/category/{category}", category)
//                .retrieve()
//                .bodyToFlux(Product.class);
//    }
//
//    public Flux<String> getCategories() {
//        return webClient.get()
//                .uri("/products/categories")
//                .retrieve()
//                .bodyToFlux(String.class);
//    }
//
//    public Mono<Product> createProduct(Product product) {
//        return webClient.post()
//                .uri("/products")
//                .bodyValue(product)
//                .retrieve()
//                .bodyToMono(Product.class);
//    }
//
//    public Mono<Product> updateProduct(Long id, Product product) {
//        return webClient.put()
//                .uri("/products/{id}", id)
//                .bodyValue(product)
//                .retrieve()
//                .bodyToMono(Product.class);
//    }
//
//    public Mono<Product> deleteProduct(Long id) {
//        return webClient.delete()
//                .uri("/products/{id}", id)
//                .retrieve()
//                .bodyToMono(Product.class);
//    }
//}

package com.example.store.product;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "https://fakestoreapi.com";

    public List<Product> getAllProducts() {
        Product[] products = restTemplate.getForObject(BASE_URL + "/products", Product[].class);
        return Arrays.asList(products);
    }

    public Product getProductById(Long id) {
        return restTemplate.getForObject(BASE_URL + "/products/" + id, Product.class);
    }

    public List<Product> getProductsByCategory(String category) {
        Product[] products = restTemplate.getForObject(
                BASE_URL + "/products/category/" + category,
                Product[].class
        );
        return Arrays.asList(products);
    }

    public List<String> getCategories() {
        String[] categories = restTemplate.getForObject(BASE_URL + "/products/categories", String[].class);
        return Arrays.asList(categories);
    }

    public Product createProduct(Product product) {
        return restTemplate.postForObject(BASE_URL + "/products", product, Product.class);
    }

    public void updateProduct(Long id, Product product) {
        restTemplate.put(BASE_URL + "/products/" + id, product);
    }

    public void deleteProduct(Long id) {
        restTemplate.delete(BASE_URL + "/products/" + id);
    }
}
