export interface OptionVote{
    optionText: string;
    votes: number;
}
export interface Poll {
    id: number;
    question: string;
    options: OptionVote[]; //options is an array of OptionVote, OptionVote representing the optionText and votes 
}
