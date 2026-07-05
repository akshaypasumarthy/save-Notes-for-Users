import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { FormGroup, FormControl } from '@angular/forms';
import { ReactiveFormsModule } from '@angular/forms';


interface CustomWindow extends Window {
  alertVisible: boolean;
}
@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent {
  LoginForm = new FormGroup({
    email: new FormControl(),
    password: new FormControl(),
    id: new FormControl(),
  });
  error: string | undefined;
  private apiUrl = 'http://localhost:5432/user';

  constructor(private http: HttpClient, private router: Router) {}

  submitHandler() {
    console.log(this.LoginForm.value)
    if(this.LoginForm.valid){
      const formData = this.LoginForm.value;

      this.http.post(this.apiUrl,formData).subscribe(
        (response:any) =>{
          if(response.message ==="loginSuccess"){
            console.log('login success')
            this.showSuccessAlert('Login successful!');
            localStorage.setItem("loggedinid",this.LoginForm.value.id);
            this.router.navigate(['/Listings']);
          }
          else{
            console.log("not login")
            console.error('Invalid credentials');
            this.error = 'Invalid email or password.';
          }
        }
      )
    }
  }
  private showSuccessAlert(message: string): void {
    const alertContainer = document.createElement('div');
    alertContainer.classList.add('alert', 'alert-success', 'position-fixed', 'top-0', 'end-0', 'm-3', 'p-2');
    alertContainer.style.zIndex = '9999'; // Increase zIndex value
    alertContainer.style.maxWidth = '300px';
  
    alertContainer.innerText = message;
  
    document.body.appendChild(alertContainer);
  
    setTimeout(() => {
      alertContainer.remove();
    }, 5000);
  }
  
  
  
}
