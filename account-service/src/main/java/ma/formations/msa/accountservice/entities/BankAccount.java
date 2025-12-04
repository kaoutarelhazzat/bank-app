package ma.formations.msa.accountservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import ma.formations.msa.accountservice.entities.enums.AccountType;
import ma.formations.msa.accountservice.models.Customer;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class BankAccount {

    @Id
    private String id;

    private Double balance;
    private LocalDate createdAt;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private String currency;

    private Long customerId;

    @Transient
    private Customer customer;
}
