package enterprise.sharma.prateek.cacheflow.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateProductRequest(

		@NotBlank(message = "SKU is required") @Pattern(regexp = "^[A-Z0-9-]{3,30}$", message = "SKU must contain 3-30 uppercase letters, numbers or hyphens")
		String sku,

		@NotBlank(message = "Product name is required") @Size(max = 150) 
		String name,

		@NotBlank(message = "Description is required") @Size(max = 1000) 
		String description,

		@NotBlank(message = "Category is required") @Size(max = 80) 
		String category,

		@NotNull(message = "Price is required") @DecimalMin(value = "0.01") 
		BigDecimal price

) {

}
