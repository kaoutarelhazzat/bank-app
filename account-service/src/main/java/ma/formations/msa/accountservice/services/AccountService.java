package ma.formations.msa.accountservice.services;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import ma.formations.msa.accountservice.clients.CustomerRestClient;
import ma.formations.msa.accountservice.entities.Account;
import ma.formations.msa.accountservice.models.Customer;
import ma.formations.msa.accountservice.repositories.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRestClient customerRestClient;

    public List<Account> listAccounts() {
        return accountRepository.findAll();
    }

    @CircuitBreaker(name = "customerService", fallbackMethod = "fallbackCustomer")
    public Customer getCustomer(Long id) {
        return customerRestClient.getCustomerById(id);
    }

    public Customer fallbackCustomer(Long id, Exception e) {
        Customer customer = new Customer();
        customer.setId(id);
        customer.setFirstName("Unknown");
        customer.setLastName("Unavailable");
        customer.setEmail("N/A");
        return customer;
    }

    public Account save(Account account) {
        return accountRepository.save(account);
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id).orElseThrow();
    }
}
