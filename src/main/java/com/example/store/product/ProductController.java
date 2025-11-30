//package com.example.store.product;
//
//import com.example.store.product.Product;
//import com.example.store.product.ProductService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/products")
//@CrossOrigin(origins = "*")
//public class ProductController {
//
//    @Autowired
//    private ProductService service;
//
//    @GetMapping
//    public Flux<Product> getAll() {
//        return service.getAllProducts();
//    }
//
//    @GetMapping("/{id}")
//    public Mono<ResponseEntity<Product>> getById(@PathVariable Long id) {
//        return service.getProductById(id)
//                .map(ResponseEntity::ok)
//                .defaultIfEmpty(ResponseEntity.notFound().build());
//    }
//
//    @GetMapping("/category/{category}")
//    public Flux<Product> getByCategory(@PathVariable String category) {
//        return service.getProductsByCategory(category);
//    }
//
//    @GetMapping("/categories")
//    public Flux<String> getCategories() {
//        return service.getCategories();
//    }
//
//    @PostMapping
//    public Mono<Product> create(@RequestBody Product product) {
//        return service.createProduct(product);
//    }
//
//    @PutMapping("/{id}")
//    public Mono<Product> update(@PathVariable Long id, @RequestBody Product product) {
//        return service.updateProduct(id, product);
//    }
//
//    @DeleteMapping("/{id}")
//    public Mono<Product> delete(@PathVariable Long id) {
//        return service.deleteProduct(id);
//    }
//}

package com.example.store.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        Product product = service.getProductById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return service.getProductsByCategory(category);
    }

    @GetMapping("/categories")
    public List<String> getCategories() {
        return service.getCategories();
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.createProduct(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody Product product) {
        service.updateProduct(id, product);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.ok().build();
    }
}
