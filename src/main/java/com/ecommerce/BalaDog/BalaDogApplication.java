package com.ecommerce.BalaDog;

import com.ecommerce.BalaDog.entity.ProductEntity;
import com.ecommerce.BalaDog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BalaDogApplication {

	public static void main(String[] args) {
		SpringApplication.run(BalaDogApplication.class, args);
	}

	@Bean
	CommandLineRunner seedProducts(ProductRepository productRepository) {
		return args -> {
			if (productRepository.count() == 0) {
				productRepository.save(new ProductEntity(1, "Dog Food", 24.99, 10));
				productRepository.save(new ProductEntity(2, "Chew Toy", 8.50, 25));
				productRepository.save(new ProductEntity(3, "Leash", 15.75, 12));
			}
		};
	}
}
