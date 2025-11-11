package com.example.catsgram.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Entity
@Table(name="cat_follow")
public class Follow {
    @Id
    @Column(unique = true)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="author_id")
    private User author;

    @JoinColumn(name="follower_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private User follower;

}
