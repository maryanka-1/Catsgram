package com.example.catsgram.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "cat_user")
@Getter
@Setter
@Builder
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "nickname", unique = true)
    private String nickname;

    @Column(name = "username")
//    @Transient
    private String username;

    @Column(name = "birthday")
    private LocalDate birthday;

    @Column(name = "email", nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    private UserState state;


}
