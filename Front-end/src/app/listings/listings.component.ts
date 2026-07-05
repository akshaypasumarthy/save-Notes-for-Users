import { Component,OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { FormGroup, FormControl } from '@angular/forms';

@Component({
  selector: 'app-listings',
  templateUrl: './listings.component.html',
  styleUrls: ['./listings.component.css']
})
export class ListingsComponent {

  LoginForm = new FormGroup({
    loggedInId: new FormControl(localStorage.getItem("loggedinid")),
    
  });
  note:string|undefined

  searchResults:any[]=[];
  private url = "http://localhost:5432/messages10";
  private deleteurl = '';
  constructor(private http:HttpClient,private router:Router){}

ngOnInit():void{
  this.http.post(this.url,this.LoginForm.value).subscribe((messages:any)=>{
    console.log(messages)
    this.searchResults=messages;
    console.log(this.searchResults);
  })
}
deleteItem(id: any) {
  this.deleteurl = `http://localhost:5432/messages/${id}`;
  
  this.http.delete(this.deleteurl).subscribe(
    (response: any) => {
      if(response.message === "deleted"){
      console.log("Item deleted successfully");
      this.refreshList();
    }},
  );
}

refreshList() {
  
  this.http.post(this.url, this.LoginForm.value).subscribe((messages: any) => {
    console.log(messages);
    this.searchResults = messages;
    console.log(this.searchResults);
  });
}

logout(){
  localStorage.removeItem('loggedinid');

    this.router.navigate(['Login']);
}
}
