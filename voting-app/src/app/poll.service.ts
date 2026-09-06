import { Poll } from './poll.models';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
    }
)   
export class PollService {
    private baseUrl = 'http://localhost:8080/api/polls'

    constructor(private http: HttpClient){}

    /*
    here we take poll object as parameter and we send a POST request to the backend
    to create a new poll

    the return statement sends the POST request to the backend, has baseURL and poll data in the body, it returns an Observable which emits the created poll data when the request is completed
    */
    createPoll(poll: Poll): Observable<Poll>{
        return this.http.post<Poll>(this.baseUrl, poll);
    }

    /*
    returns an array of type Poll from the backend, will fetch all the polls
    */
    getPolls(): Observable<Poll[]>{
        return this.http.get<Poll[]>(this.baseUrl);
    }

    /* Sends a user's vote to the backend.

  pollId identifies the poll being voted on.
  optionIndex identifies the selected option.

  The request is sent to:
  http://localhost:8080/api/polls/vote

  It sends this JSON data:
  {
    pollId: 1,
    optionIndex: 0
  }

  Observable<void> means the backend does not return meaningful data.

  Backticks are required so ${this.baseUrl} is replaced correctly.

  The request is only sent when you subscribe to the Observable. */

    vote(pollId: number, optionIndex: number): Observable<void> {
        const url = '${this.baseUrl}/vote';
        return this.http.post<void>(url, {pollId, optionIndex});
    }
}
