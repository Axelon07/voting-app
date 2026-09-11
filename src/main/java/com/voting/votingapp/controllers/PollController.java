package com.voting.votingapp.controllers;

import com.voting.votingapp.model.Poll;
import com.voting.votingapp.request.Vote;
import com.voting.votingapp.services.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/polls")
@CrossOrigin("http://localhost:4200/")
public class PollController {

    @Autowired
    private PollService pollService;

    @PostMapping
    public Poll createPoll(@RequestBody Poll poll) {
        return pollService.createPoll(poll); //calls service to create a poll
    }

    @GetMapping
    public List<Poll> getAllPolls() {

        return pollService.getAllPolls(); //calls service to fetch all polls in our application
    }

    //method to fetch the poll by using its Id hence the use of PathVariable
    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPoll(@PathVariable Long id) {
        return pollService.getPollById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); //if poll found return ok or else return notFound
    }

    /*POST request to implement the voting functionality, whenever use wants to vote they will call this API, will contain
        RequestBody and vote_object and a class will be created that will have the vote and then it will be passed onto
        service layer
     */

    /*we are creating a method vote inside PollService and passing PollId(against which the vote will be casted) and
        OptionIndex(out of all options which option is to be selected) */
    @PostMapping("/vote")
    public void vote(@RequestBody Vote vote) {
        pollService.vote(vote.getPollId(), vote.getOptionIndex());

    }
}
