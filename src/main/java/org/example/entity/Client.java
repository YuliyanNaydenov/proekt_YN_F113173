package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@ToString(callSuper = true)
@Builder
@Table(name = "client")
public class Client extends BaseEntity {

    @NotBlank(message = "Client name cannot be blank!")
    private String name;

    @Column(nullable = false)
    private boolean hasPaid;

    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Transport> transports;

}