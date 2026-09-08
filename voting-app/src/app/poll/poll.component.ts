import { Component, OnInit } from '@angular/core';
import { Poll } from '../poll.models';
import { PollService } from '../poll.service';

@Component({
  selector: 'app-poll',
  standalone: true,
  templateUrl: './poll.component.html',
  styleUrl: './poll.component.css'
})
export class PollComponent implements OnInit{
  polls: Poll[] = [];

  constructor(private pollService: PollService){

  }

  ngOnInit(): void {
      this.loadPolls(); //this will load all the polls for us when the component is initialized for the first time
  }

  /*fetches all the polls from the backend using pollservice, using susbcribe because getPolls returns and ovservable and it
  listens to data asynchronously which means the application doesnt free
  while waiting for the data */
  loadPolls(){
    this.pollService.getPolls().subscribe({
      next: (data) => {
        this.polls = data;
      },
      error: (error) => {
        console.error("Error fetching polls: ", error);
      }
    });
  }
}