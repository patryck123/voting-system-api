package com.patryck.voting.controller;
import com.patryck.voting.entity.*;
import com.patryck.voting.repository.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api") @RequiredArgsConstructor
@Tag(name = "Votação", description = "Sistema de enquetes e votação")
public class VotingController {
    private final PollRepository pollRepo;
    private final PollOptionRepository optionRepo;
    private final VoteRepository voteRepo;
    @PostMapping("/polls") public ResponseEntity<Poll> createPoll(@RequestBody Poll poll) { return ResponseEntity.status(HttpStatus.CREATED).body(pollRepo.save(poll)); }
    @GetMapping("/polls") public ResponseEntity<List<Poll>> getPolls() { return ResponseEntity.ok(pollRepo.findAll()); }
    @GetMapping("/polls/active") public ResponseEntity<List<Poll>> getActive() { return ResponseEntity.ok(pollRepo.findByActiveTrue()); }
    @GetMapping("/polls/{id}") public ResponseEntity<Poll> getPoll(@PathVariable Long id) { return pollRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @PostMapping("/polls/{id}/vote") @Transactional @Operation(summary = "Votar em uma opção — um voto por votante")
    public ResponseEntity<?> vote(@PathVariable Long id, @RequestParam Long optionId, @RequestParam String voterId) {
        if (voteRepo.existsByPollIdAndVoterId(id, voterId)) return ResponseEntity.status(HttpStatus.CONFLICT).body("Você já votou nesta enquete");
        PollOption option = optionRepo.findById(optionId).orElse(null);
        if (option == null) return ResponseEntity.notFound().build();
        option.setVoteCount(option.getVoteCount() + 1); optionRepo.save(option);
        return ResponseEntity.status(HttpStatus.CREATED).body(voteRepo.save(Vote.builder().pollId(id).optionId(optionId).voterId(voterId).build()));
    }
    @GetMapping("/polls/{id}/results") @Operation(summary = "Resultado da enquete") public ResponseEntity<Poll> results(@PathVariable Long id) { return pollRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
}
