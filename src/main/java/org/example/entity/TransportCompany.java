package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.example.validator.InvalidNames;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "transport_company")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class TransportCompany extends BaseEntity {

    @Column(name = "name", nullable = false)
    @NotBlank(message = "Transport company name cannot be blank!")
    @Size(max = 30, message = "Transport company name can be up to 30 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Transport company name must start with a capital letter!")
    private String name;

    @Column(name = "initial_capital", nullable = false)
    @NotNull
    @PositiveOrZero
    private BigDecimal initialCapital;


    @OneToMany(
            mappedBy = "company",
            fetch = FetchType.LAZY,
            cascade = CascadeType.PERSIST,
            orphanRemoval = true
    )
    @ToString.Exclude
    private Set<Employee> employees;

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY)
    private Set<Transport> transports;

    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setCompany(this);
    }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        employee.setCompany(null);
    }
}

