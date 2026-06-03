package com.patryck.voting.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name = "votes", uniqueConstraints = @UniqueConstraint(columnNames = {"poll_id", "voter_id"}))
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Vote {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "poll_id", nullable = false) private Long pollId;
    @Column(name = "voter_id", nullable = false) private String voterId;
    @Column(nullable = false) private Long optionId;
    @Column(nullable = false, updatable = false) private LocalDateTime votedAt;
    @PrePersist protected void onCreate() { votedAt = LocalDateTime.now(); }
}
