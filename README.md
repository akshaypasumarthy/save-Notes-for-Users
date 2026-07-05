# MiniAssignmentMain

### `PROBLEM STATEMENT`
Create an application to save Notes for Users

-  A system needs to store the notes of different users.
- After a user successfully logins into the application, the API should return recent 10 notes.
- The system needs to delete all the notes other than last 10 recent notes on the hourly basis.

## Dependcies used
### FRONT END DEPENDCIES
-    bootstrap
-    rxjs
-    tslib
-    zone.js
### BACK END DEPENDCIES
- spring-boot-starter-data-jdbc
- spring-boot-starter-data-jpa
- spring-boot-starter-thymeleaf
- spring-boot-starter-web
- mssql-jdbc
- mysql-connector-j
- spring-boot-starter-test

# `STEPS THAT ARE FOLLOWED TO CREATE THIS PROJECT`
- Firstly i had created the backend and the followed by front end
- Back End
  - firstly i had created the user authentication and registration and for this i have used the Exit test authentication 
  - Then after i had created  get all notes of the user and then after recent 10 and delete old notes 
  - The first approach i though is after login only the remaining routings should be activated but there is error encountered after doing like this so i have used another approach like setting the data in local storage and then getting the data in backend.
  - Firstly i had used the jpa to get all 10 notes 
  - Then for deleting all the older notes i had used 2 lists which is all top10 as one list and all messages as one list and then removed top10 in all messages and then removed the remaining list from database.

- Front End
    - I just had created the normal LOGIN and REGISTER page and added the routes to the website and also i have not created any particular service class for the front end i have written the service methods inside component.ts files it slef
    - The major thing i had did in front end is validations and the route guard 

## Development server

- Front End
    - Run `ng serve` for a dev server. Navigate to `http://localhost:4200/`. The application will automatically reload if you change any of the source files.
- Back End
    - Run `mvn spring-boot:run` for a Backend server. Navigate to `http://localhost:5432/`. The application will automatically reload if you change any of the source files.


## Build

Run `ng build` to build the project. The build artifacts will be stored in the `dist/` directory.



## Running end-to-end tests

Run `ng e2e` to execute the end-to-end tests via a platform of your choice. To use this command, you need to first add a package that implements end-to-end testing capabilities.


