package enterprise.sharma.prateek.cacheflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import enterprise.sharma.prateek.cacheflow.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	Optional<Product> findByIdAndActiveTrue(Long id);

	List<Product> findByActiveTrueOrderByNameAsc();

	List<Product> findByCategoryIgnoreCaseAndActiveTrueOrderByNameAsc(String category);

}
