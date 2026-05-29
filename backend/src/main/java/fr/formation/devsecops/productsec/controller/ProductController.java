package fr.formation.devsecops.productsec.controller;

import fr.formation.devsecops.productsec.domain.Product;
import fr.formation.devsecops.productsec.repository.ProductRepository;
import fr.formation.devsecops.productsec.service.ProductSearchService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repository;
    private final ProductSearchService searchService;

    public ProductController(ProductRepository repository, ProductSearchService searchService) {
        this.repository = repository;
        this.searchService = searchService;
    }

    @GetMapping
    public List<Product> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam(defaultValue = "") String q) {
        return searchService.search(q);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody Product product) {
        // Vulnérabilité volontaire : pas de validation, pas de DTO, pas de contrôle d'unicité robuste.
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        existing.setReference(product.getReference());
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        existing.setCategory(product.getCategory());
        existing.setInternalNote(product.getInternalNote());
        existing.setOwnerUsername(product.getOwnerUsername());
        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @RequestHeader(name = "X-ROLE", defaultValue = "USER") String role) {
        // Vulnérabilité volontaire : l'autorisation est déduite d'un header contrôlé par le client.
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "ADMIN role required");
        }
        repository.deleteById(id);
    }
}
