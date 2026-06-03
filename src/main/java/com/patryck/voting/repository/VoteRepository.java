package com.patryck.voting.repository;
import com.patryck.voting.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByPollIdAndVoterId(Long pollId, String voterId);
}
