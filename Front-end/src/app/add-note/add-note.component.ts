import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { FormGroup, FormBuilder, Validators, AbstractControl } from '@angular/forms';

export function specialCharacterValidator(control: AbstractControl): { [key: string]: boolean } | null {
  const specialCharacterPattern = /^[!@#$%^&*(),.?":{}|<>]+$/;
  if (control.value && !specialCharacterPattern.test(control.value)) {
    return { containsSpecialCharacter: true };
  }
  return null;
}

@Component({
  selector: 'app-add-note',
  templateUrl: './add-note.component.html',
  styleUrls: ['./add-note.component.css']
})
export class AddNoteComponent {

  NoteForm: FormGroup;
  errorMessage: string = '';

  private apiUrl = 'http://localhost:5432/messages';

  constructor(private http: HttpClient, private router: Router, private fb: FormBuilder) {
    this.NoteForm = this.fb.group({
      note: ['', [Validators.required, Validators.maxLength(500), specialCharacterValidator]],
      loggedInId: [localStorage.getItem('loggedinid')]
    });
  }

  submitHandler() {
    if (this.NoteForm.valid) {
    const formData = this.NoteForm.value;
    const noteText = formData.note;
    console.log(formData,noteText)
    const containsAlphabetsOrNumbers = /[a-zA-Z0-9]/.test(noteText);
    if (containsAlphabetsOrNumbers) {
      console.log("hi")
      this.errorMessage = 'Note should only contain special characters.';
    } else {
      this.errorMessage = '';
      this.http.post(this.apiUrl, formData).subscribe(
        (response: any) => {
          this.router.navigate(['/Listings']);
        }
      );
    }
  }
  else{
    console.log("error")
    const formData = this.NoteForm.value;
    const noteText = formData.note;
    console.log(formData,noteText)
    const containsAlphabetsOrNumbers = /[a-zA-Z0-9]/.test(noteText);
    if (containsAlphabetsOrNumbers) {
      console.log("hi")
      this.errorMessage = 'Note should only contain special characters.';
  }
  }
}
  private showSuccessAlert(message: string): void {
    const alertContainer = document.createElement('div');
    alertContainer.classList.add('alert', 'alert-success', 'position-fixed', 'top-0', 'end-0', 'm-3');
    alertContainer.style.zIndex = '9999';
    alertContainer.innerText = message;
    document.body.appendChild(alertContainer);

    setTimeout(() => {
      alertContainer.remove();
    }, 5000);
  }
  logout(){
    localStorage.removeItem('loggedinid');
  
      this.router.navigate(['Login']);
  }
  back(){
    this.router.navigate(['Listings'])
  }
}
