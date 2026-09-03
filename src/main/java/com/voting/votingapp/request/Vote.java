package com.voting.votingapp.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data //auto generates getters and setters for variables
@NoArgsConstructor
public class Vote {
    private Long PollId;
    private int optionIndex;
}
