package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@Builder
@Table(name = "employee")
public class Employee extends BaseEntity {

    @NotBlank(message = "Employee name cannot be blank!")
    private String name;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Employee qualification cannot be null!")
    @Column(nullable = false)
    private Qualification qualification;

    @Positive(message = "Employee salary must be positive!")
    @Column(nullable = false)
    private BigDecimal salary;

    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull
    @JoinColumn(name = "company_id", nullable = false)
    private TransportCompany company;

}