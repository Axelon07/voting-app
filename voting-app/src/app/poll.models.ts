export interface OptionVote{
    optionText: string;
    voteCount: number;
}
export interface Poll {
    id: number;
    question: string;
    options: OptionVote[]; //options is an array of OptionVote, OptionVote representing the optionText and votes 
}
