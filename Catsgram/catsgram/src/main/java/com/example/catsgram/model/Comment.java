package com.example.catsgram.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cat_comment")
public class Comment {

    @EmbeddedId
    private CommentId id;

    @Column(name = "text", nullable = false, length = 500)
    private String text;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
//    @JsonBackReference
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
//    @JsonBackReference
    @JoinColumn(name = "post_id", nullable = false)
    @MapsId("postId")
    private Post post;

    @Column(name="creation_date")
    @Builder.Default
    private LocalDate creationDate = LocalDate.now();
}
