package com.ecom.user_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String name ;
    @Column(nullable = false,unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    private String phone;
    private String roles;
    private Instant createdAt ;
    private Instant updatedAt ;

    @PrePersist  //@PrePersist → Runs automatically before a new entity is inserted into the database.
    public void pre_persist(){
        createdAt = Instant.now();
        updatedAt = createdAt;
    }

    @PreUpdate //@PreUpdate → Runs automatically before an existing entity is updated in the database.
    public void pre_update(){
        updatedAt = Instant.now();
    }

}
