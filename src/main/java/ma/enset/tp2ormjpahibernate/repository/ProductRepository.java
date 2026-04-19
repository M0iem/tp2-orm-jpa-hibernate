package ma.enset.tp2ormjpahibernate.repository;

import ma.enset.tp2ormjpahibernate.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByNameContains(String kw);
}
