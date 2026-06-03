package com.patryck.voting.repository;
import com.patryck.voting.entity.PollOption;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PollOptionRepository extends JpaRepository<PollOption, Long> {}
