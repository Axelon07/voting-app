package com.voting.votingapp.services;

import com.voting.votingapp.model.OptionVote;
import com.voting.votingapp.model.Poll;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.voting.votingapp.repositories.PollRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {

    private final PollRepository pollRepository;
    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public void vote(Long pollId, int optionIndex) {
        /* Steps -
        1.Get poll object from db
        2.get all options
        3.if index for vote isn't valid show error
        4.get option that user selects and
        5.then increment the vote against that option
        6. save incremented vote option into the db
         */

        //step 1
        Poll poll = pollRepository.findById(pollId).orElseThrow(() -> new RuntimeException("Poll not found"));

        //step 2
        List<OptionVote> options = poll.getOptions();

        //step 3
        if (optionIndex < 0 || optionIndex >= options.size()) {
            throw new IllegalArgumentException("Invalid option index");
        }

        //step 4
        OptionVote selectedOption = options.get(optionIndex);

        //step 5
        selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);

        //step 6
        pollRepository.save(poll);
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll); //pollRepository will be our interface to the db
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return pollRepository.findById(id);
    }
}
