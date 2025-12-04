package ma.formations.msa.accountservice.web;

import lombok.RequiredArgsConstructor;
import ma.formations.msa.accountservice.clients.CustomerRestClient;
import ma.formations.msa.accountservice.entities.Account;
import ma.formations.msa.accountservice.models.Customer;
import ma.formations.msa.accountservice.repositories.AccountRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AccountRestController {

    private final AccountRepository repo;
    private final CustomerRestClient customerRestClient;

    // ---------------------------------------------
    // 🟦 GET ACCOUNT WITH CIRCUIT BREAKER
    // ---------------------------------------------
    @GetMapping("/accounts/{id}")
    @CircuitBreaker(name = "customerServiceCB", fallbackMethod = "customerFallback")
    public ResponseEntity<?> getAccount(@PathVariable Long id) {
        Account acc = repo.findById(id).orElse(null);
        if (acc == null)
            return ResponseEntity.internalServerError()
                    .body(Map.of("message", "Account not found"));

        Customer customer = customerRestClient.getCustomerById(acc.getCustomerId());
        acc.setCustomer(customer);

        return ResponseEntity.ok(acc);
    }

    // ---------------------------------------------
    // 🟥 FALLBACK METHOD
    // ---------------------------------------------
    public ResponseEntity<?> customerFallback(Long id, Exception e) {
        return ResponseEntity.ok(
                Map.of("message", "Customer Service is unavailable (fallback activated)",
                        "accountId", id,
                        "customer", "N/A"));
    }

    // ---------------------------------------------
    // 🟦 GET ALL ACCOUNTS
    // ---------------------------------------------
    @GetMapping("/accounts")
    public List<Account> accounts() {
        return repo.findAll();
    }
}
