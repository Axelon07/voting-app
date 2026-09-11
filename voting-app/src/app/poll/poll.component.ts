import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Poll } from '../poll.models';
import { PollService } from '../poll.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-poll',
  standalone: true,
  imports:[CommonModule, FormsModule],
  templateUrl: './poll.component.html',
  styleUrl: './poll.component.css'
})
export class PollComponent implements OnInit{
  polls: Poll[] = [];

  constructor(private pollService: PollService, private cdr: ChangeDetectorRef){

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
        console.log('Polls received by Angular:', data);
        this.polls = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error("Error fetching polls: ", error);
      }
    });
  }
}