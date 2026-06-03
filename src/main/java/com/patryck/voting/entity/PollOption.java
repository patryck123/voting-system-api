package com.patryck.voting.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name = "poll_options") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PollOption {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "poll_id") private Poll poll;
    @Column(nullable = false) private String optionText;
    @Builder.Default private Long voteCount = 0L;
}
