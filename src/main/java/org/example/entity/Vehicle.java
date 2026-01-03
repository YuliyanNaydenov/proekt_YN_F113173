package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@ToString(callSuper = true)
@Builder
@Table(name = "vehicle")
public class Vehicle extends BaseEntity {

    @NotBlank(message = "Registration number cannot be blank!")
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    @NotNull (message = "Vehicle type must be selected")
    @Column(nullable = false)
    private VehicleType type;

    @ManyToOne (fetch = FetchType.LAZY)
    @NotNull(message = "Vehicle must belong to company!")
    @JoinColumn(name = "company_id", nullable = false)
    private TransportCompany company;
}

