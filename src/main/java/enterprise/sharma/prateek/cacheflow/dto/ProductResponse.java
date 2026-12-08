package enterprise.sharma.prateek.cacheflow.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import enterprise.sharma.prateek.cacheflow.entity.Product;

public record ProductResponse(

		Long id, String sku, String name, String description, String category, BigDecimal price, boolean active,
		LocalDateTime createdAt, LocalDateTime updatedAt

) {

	public static ProductResponse from(Product product) {

		return new ProductResponse(product.getId(), product.getSku(), product.getName(), product.getDescription(),
				product.getCategory(), product.getPrice(), product.isActive(), product.getCreatedAt(),
				product.getUpdatedAt());
	}

}
