package ma.formations.msa.accountservice.repositories;

import ma.formations.msa.accountservice.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
