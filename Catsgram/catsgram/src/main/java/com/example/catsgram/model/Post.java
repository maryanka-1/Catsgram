package com.example.catsgram.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cat_post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author;

    @Column(name="creation_date")
    @Builder.Default
    private LocalDate creationDate = LocalDate.now();

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(name = "description")
    private String description;


//    public Post(String description, Integer id, @NonNull User author, @NonNull String photoUrl) {
//        this.description = description;
//        this.id = id;
//        this.author = author;
//        this.creationDate = LocalDate.now();
//        this.photoUrl = photoUrl;
//    }
}
