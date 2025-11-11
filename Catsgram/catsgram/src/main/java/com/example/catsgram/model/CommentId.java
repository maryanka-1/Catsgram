package com.example.catsgram.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.Random;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class CommentId implements Serializable {

    private Long postId;

    @Column(nullable = false)
    private long serviceNumber;

}
