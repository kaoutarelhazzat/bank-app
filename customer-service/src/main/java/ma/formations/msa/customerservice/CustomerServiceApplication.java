package ma.formations.msa.customerservice;

import ma.formations.msa.customerservice.entities.Customer;
import ma.formations.msa.customerservice.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository repo){
		return args -> {
			repo.save(Customer.builder()
					.firstName("Mohammadi")
					.lastName("Imane")
					.email("imane@gmail.com")
					.build());

			repo.save(Customer.builder()
					.firstName("Ismaili")
					.lastName("Aymane")
					.email("aymane@gmail.com")
					.build());
		};
	}
}
