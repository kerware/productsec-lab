package fr.formation.devsecops.productsec.repository;

import fr.formation.devsecops.productsec.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByReference(String reference);
}
