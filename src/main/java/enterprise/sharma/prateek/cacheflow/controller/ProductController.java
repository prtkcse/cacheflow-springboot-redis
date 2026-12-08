package enterprise.sharma.prateek.cacheflow.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import enterprise.sharma.prateek.cacheflow.dto.CreateProductRequest;
import enterprise.sharma.prateek.cacheflow.dto.UpdateProductRequest;
import enterprise.sharma.prateek.cacheflow.dto.ProductResponse;

import enterprise.sharma.prateek.cacheflow.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private static final Logger log = LoggerFactory.getLogger(ProductController.class);

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request) {

		log.info("createProduct request received : " + request);

		ProductResponse productResponse = service.createProduct(request);

		log.info("productResponse : " + productResponse);

		return ResponseEntity.status(HttpStatus.CREATED).body(productResponse);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {

		log.info("getProduct request received with id : " + id);

		ProductResponse productResponse = service.getProduct(id);

		log.info("productResponse : " + productResponse);

		return ResponseEntity.ok(productResponse);
	}

	@GetMapping
	public ResponseEntity<List<ProductResponse>> getAllProducts() {

		log.info("getAllProduct request received");

		List<ProductResponse> productResponses = service.getAllProducts();

		log.info("productResponses : " + productResponses);

		return ResponseEntity.ok(productResponses);
	}

	@GetMapping("/category/{category}")
	public ResponseEntity<List<ProductResponse>> getProductsByCategory(@PathVariable String category) {

		log.info("getProductsByCategory request received with category : "+category);

		List<ProductResponse> productResponses = service.getProductsByCategory(category);

		log.info("productResponses : " + productResponses);

		return ResponseEntity.ok(productResponses);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id,
			@Valid @RequestBody UpdateProductRequest request) {
		
		log.info("updateProduct request received with id : "+id+" and request : "+request);

		ProductResponse productResponse = service.updateProduct(id, request);

		log.info("productResponse : " + productResponse);

		return ResponseEntity.ok(productResponse);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
		
		log.info("deleteProduct request received with id : "+id);

		service.deleteProduct(id);

		return ResponseEntity.noContent().build();
	}

	// Demonstration endpoint: deliberately bypasses Spring caching
	@GetMapping("/uncached/{id}")
	public ResponseEntity<ProductResponse> getProductWithoutCache(@PathVariable Long id) {
		
		log.info("getProductWithoutCache request received with id : "+id);

		ProductResponse productResponse = service.getProductWithoutCache(id);

		log.info("productResponse : " + productResponse);

		return ResponseEntity.ok(productResponse);
	}

}
