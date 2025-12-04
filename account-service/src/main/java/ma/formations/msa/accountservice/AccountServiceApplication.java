package ma.formations.msa.accountservice;

import ma.formations.msa.accountservice.entities.Account;
import ma.formations.msa.accountservice.entities.enums.AccountType;
import ma.formations.msa.accountservice.repositories.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    // --------------------------------------------------------
    //  INITIAL DATA (H2 IN MEMORY)
    // --------------------------------------------------------
    @Bean
    CommandLineRunner init(AccountRepository repo) {
        return args -> {

            repo.save(Account.builder()
                    .balance(12000.0)
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(1L)
                    .build());

            repo.save(Account.builder()
                    .balance(8500.0)
                    .type(AccountType.SAVING_ACCOUNT)
                    .customerId(2L)
                    .build());

            repo.save(Account.builder()
                    .balance(4300.0)
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(3L)
                    .build());
        };
    }
}
