package com.patryck.voting.repository;
import com.patryck.voting.entity.Poll;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PollRepository extends JpaRepository<Poll, Long> {
    List<Poll> findByActiveTrue();
}
