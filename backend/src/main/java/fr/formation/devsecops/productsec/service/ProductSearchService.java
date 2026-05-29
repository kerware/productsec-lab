package fr.formation.devsecops.productsec.service;

import fr.formation.devsecops.productsec.domain.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductSearchService {
    private final JdbcTemplate jdbcTemplate;

    public ProductSearchService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Product> search(String q) {
        // Vulnérabilité volontaire : concaténation directe d'une entrée utilisateur dans SQL.
        String sql = "select * from products where lower(name) like lower('%" + q + "%') "
                + "or lower(description) like lower('%" + q + "%')";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Product p = new Product();
            p.setId(rs.getLong("id"));
            p.setReference(rs.getString("reference"));
            p.setName(rs.getString("name"));
            p.setDescription(rs.getString("description"));
            p.setPrice(rs.getObject("price", BigDecimal.class));
            p.setStock(rs.getInt("stock"));
            p.setCategory(rs.getString("category"));
            p.setInternalNote(rs.getString("internal_note"));
            p.setOwnerUsername(rs.getString("owner_username"));
            return p;
        });
    }
}
