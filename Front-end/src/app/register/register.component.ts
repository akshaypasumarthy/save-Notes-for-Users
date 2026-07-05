import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { FormGroup, FormControl } from '@angular/forms';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css'],
})
export class RegisterComponent {
  RegisterForm = new FormGroup({
    email: new FormControl(),
    password: new FormControl(),
    id: new FormControl(),
    firstname: new FormControl(),
    lastname: new FormControl(),
  });
  error: string | undefined;
  private apiUrl = 'http://localhost:5432/users';

  constructor(private http: HttpClient, private router: Router) {}

  submitHandler() {
    console.log(this.RegisterForm.value);
    if (this.RegisterForm.valid) {
      const formData = this.RegisterForm.value;

      this.http.post(this.apiUrl, formData).subscribe(
        (response: any) => {
          console.log(response);
          if (response.message === 'RegisterSuccess') {
            console.log('Register success');
            this.showSuccessAlert('Register successful!');
            this.router.navigate(['/Login']);
          } else {
            console.log('Registration failed');
            console.error('Registration failed');
            this.error = 'Registration failed. Please try again.';
          }
        },

      );
    }
  }

  private showSuccessAlert(message: string): void {
    const alertContainer = document.createElement('div');
    alertContainer.classList.add(
      'alert',
      'alert-success',
      'position-fixed',
      'top-0',
      'end-0',
      'm-3'
    );
    alertContainer.style.zIndex = '9999';
    alertContainer.innerText = message;
    document.body.appendChild(alertContainer);

    setTimeout(() => {
      alertContainer.remove();
    }, 5000);
  }
}
