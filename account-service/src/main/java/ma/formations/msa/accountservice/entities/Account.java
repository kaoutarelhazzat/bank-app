package ma.formations.msa.accountservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.formations.msa.accountservice.models.Customer;
import ma.formations.msa.accountservice.entities.enums.AccountType;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double balance;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private Long customerId;

    @Transient
    private Customer customer; // <-- ADD THIS
}
