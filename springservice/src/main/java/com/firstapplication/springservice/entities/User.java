package com.firstapplication.springservice.entities;

import com.firstapplication.springservice.enums.Roles;
import com.firstapplication.springservice.interfaces.Users;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appusers")
@Getter
@Setter
public class User implements Users {

    @Id
    @GeneratedValue
    private UUID userId;
    @Column(nullable = false)
    private String userName;
    @Email
    @Column(nullable = false)
    private String userEmail;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private Roles role;
    @CreationTimestamp
    private LocalDateTime createdTime;
}
