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
    //element collection creates a separate table and it will take id from above and the options from here to create a table using those.
    private List<String> options = new ArrayList<>(); //instead of creating a separate entity it auto creates a table using those 2 variables.

    @ElementCollection
    private List<Long> votes = new ArrayList<>();
}