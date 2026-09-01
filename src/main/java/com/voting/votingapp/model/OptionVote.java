package com.voting.votingapp.model;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
    entity created to merge votes and options together so that both can be tracked at the same time
    without needing a seperate entity for both, we now will know which option  will have that
    particular vote.
 */
@Data
@NoArgsConstructor
@Embeddable //embeddable
public class OptionVote {
    private String voteOption;
    private Long voteCount = 0L; //default value for voteCount
}
