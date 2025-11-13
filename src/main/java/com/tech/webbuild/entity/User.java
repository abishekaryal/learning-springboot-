package com.tech.webbuild.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DialectOverride;
import org.hibernate.annotations.Where;

@Setter
@Getter
@Entity
//@Where(clause = "is_deleted=false")
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true)
    private String username;
    private String password;
    @Column(unique = true)
    private String email;
    private String phone;
    private String fullName;
    private String address;
    private String city;
    private String state;
    private boolean isDeleted=false;


}
