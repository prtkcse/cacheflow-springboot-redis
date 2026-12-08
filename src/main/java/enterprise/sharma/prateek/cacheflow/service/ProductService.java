package enterprise.sharma.prateek.cacheflow.service;

import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;

import enterprise.sharma.prateek.cacheflow.dto.CreateProductRequest;
import enterprise.sharma.prateek.cacheflow.dto.ProductResponse;
import enterprise.sharma.prateek.cacheflow.dto.UpdateProductRequest;
import enterprise.sharma.prateek.cacheflow.entity.Product;
import enterprise.sharma.prateek.cacheflow.exception.ProductNotFoundException;
import enterprise.sharma.prateek.cacheflow.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository repository;

	public ProductService(ProductRepository repository) {
		this.repository = repository;
	}

	// ------------------------------------------------
	// CREATE PRODUCT
	// ------------------------------------------------

	@Transactional
	@Caching(evict = { @CacheEvict(cacheNames = "activeProducts", allEntries = true),
			@CacheEvict(cacheNames = "productsByCategory", allEntries = true) })
	public ProductResponse createProduct(CreateProductRequest request) {

		Product product = new Product(request.sku(), request.name(), request.description(), request.category(),
				request.price());

		Product savedProduct = repository.save(product);

		return ProductResponse.from(savedProduct);
	}

	// ------------------------------------------------
	// GET PRODUCT BY ID
	// ------------------------------------------------

	@Transactional(readOnly = true)
	@Cacheable(cacheNames = "productById", key = "#id")
	public ProductResponse getProduct(Long id) {

		Product product = repository.findByIdAndActiveTrue(id).orElseThrow(() -> new ProductNotFoundException(id));

		return ProductResponse.from(product);
	}

	// ------------------------------------------------
	// GET ALL ACTIVE PRODUCTS
	// ------------------------------------------------

	@Transactional(readOnly = true)
	@Cacheable(cacheNames = "activeProducts", key = "'all'")
	public List<ProductResponse> getAllProducts() {

		return repository.findByActiveTrueOrderByNameAsc().stream().map(ProductResponse::from).toList();
	}

	// ------------------------------------------------
	// GET PRODUCTS BY CATEGORY
	// ------------------------------------------------

	@Transactional(readOnly = true)
	@Cacheable(cacheNames = "productsByCategory", key = "#category.toLowerCase()", condition = "#category != null && !#category.isBlank()")
	public List<ProductResponse> getProductsByCategory(String category) {

		return repository.findByCategoryIgnoreCaseAndActiveTrueOrderByNameAsc(category).stream()
				.map(ProductResponse::from).toList();
	}

	// ------------------------------------------------
	// UPDATE PRODUCT
	// ------------------------------------------------

	@Transactional
	@Caching(put = { @CachePut(cacheNames = "productById", key = "#id") }, evict = {
			@CacheEvict(cacheNames = "activeProducts", allEntries = true),
			@CacheEvict(cacheNames = "productsByCategory", allEntries = true) })
	public ProductResponse updateProduct(Long id, UpdateProductRequest request) {

		Product product = repository.findByIdAndActiveTrue(id).orElseThrow(() -> new ProductNotFoundException(id));

		product.update(request.name(), request.description(), request.category(), request.price());

		Product updatedProduct = repository.save(product);

		return ProductResponse.from(updatedProduct);
	}

	// ------------------------------------------------
	// DELETE PRODUCT (SOFT DELETE)
	// ------------------------------------------------

	@Transactional
	@Caching(evict = { @CacheEvict(cacheNames = "productById", key = "#id"),
			@CacheEvict(cacheNames = "activeProducts", allEntries = true),
			@CacheEvict(cacheNames = "productsByCategory", allEntries = true) })
	public void deleteProduct(Long id) {

		Product product = repository.findByIdAndActiveTrue(id).orElseThrow(() -> new ProductNotFoundException(id));

		product.deactivate();

		repository.save(product);
	}

	// ------------------------------------------------
	// GET PRODUCT WITHOUT CACHE
	// ------------------------------------------------

	@Transactional(readOnly = true)
	public ProductResponse getProductWithoutCache(Long id) {

		Product product = repository.findByIdAndActiveTrue(id).orElseThrow(() -> new ProductNotFoundException(id));

		return ProductResponse.from(product);
	}

}
