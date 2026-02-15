package com.example.catsgram.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "cat_chat")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    private User userFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id")
    private User userTo;

    @Column(name = "send_date")
    @Builder.Default
    private LocalDateTime data = LocalDateTime.now();

    @Column(name = "message")
    private String message;

    @Column(name = "user_read")
    @Builder.Default
    private boolean userRead = false;

}
