package spring_sorting_pagination.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	// Seed the database with example products on startup if empty.
	@Bean
	public CommandLineRunner loadData(ProductRepository productRepository) {
		return args -> {
			if (productRepository.count() == 0) {
				productRepository.saveAll(List.of(
						new Product(null, "Apple iPhone 13", 799.99),
						new Product(null, "Samsung Galaxy S21", 699.00),
						new Product(null, "Sony WH-1000XM4 Headphones", 349.95),
						new Product(null, "Dell XPS 13 Laptop", 999.99),
						new Product(null, "Amazon Echo Dot (4th Gen)", 49.99),
						new Product(null, "Logitech MX Master 3 Mouse", 99.99),
						new Product(null, "HP 24-inch Monitor", 159.99),
						new Product(null, "Nintendo Switch Console", 299.00),
						new Product(null, "Kindle Paperwhite", 129.99),
						new Product(null, "Premium Coffee Beans - 1kg", 24.50),
						new Product(null, "iPhone 17", 17500.00)
				));
			}
		};
	}

}
