package com.patryck.voting.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
@Entity @Table(name = "polls") @Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Poll {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String question;
    @Column(nullable = false) private String createdBy;
    private LocalDateTime endsAt;
    @Builder.Default private Boolean active = true;
    @OneToMany(mappedBy = "poll", cascade = CascadeType.ALL, fetch = FetchType.EAGER) private List<PollOption> options;
    @Column(nullable = false, updatable = false) private LocalDateTime createdAt;
    @PrePersist protected void onCreate() { createdAt = LocalDateTime.now(); }
}
