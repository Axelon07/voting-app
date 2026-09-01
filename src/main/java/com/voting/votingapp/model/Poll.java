package com.voting.votingapp.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/*This entity will store the basic info about each poll like id and question
this will create another table i.e poll_options which will have things like
poll_id, poll_options etc and then the third table created will be poll_votes
which will have poll_id and poll_votes
 */
@Entity
@Data
@NoArgsConstructor
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id; //poll will have an id
    private String question; //it will also have a question which will gave multiple options to select from.
    //options will be linked to poll and there will be votes which will also be linked to poll

    @ElementCollection
    //element collection creates a separate table using poll_id from above and OptionVote entity columns.
    //here along with option we are also storing OptionVote now, this has been done to store options with votes.
    private List<OptionVote> options = new ArrayList<>(); //instead of creating a separate entity it auto creates a table using those 2 variables.
    /*
    so after updating the plan, we now have 2 tables instead of 3 tables (poll table which has id and question columns
    and poll_options which has poll_id, vote_count, vote_option. poll_options has been commented out for now
     */


    /*@ElementCollection
    private List<Long> votes = new ArrayList<>();
    we remove this for now since it does not meet out plans to link votes and options
    */
}