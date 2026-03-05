# jeterGutierrez_RestCrudApp
This is a project that establishes a rest api for a student database using mysql, java, jpa, and spring. The process consists of the usage of a controller, entities, service and repository the main functionality to launch the app is located in  /studentDb/src/main/java/com/mthree/studentDb/StudentDbApplication.java


Establish the commit statement for the project StudentDbApplication.jav
- Create the
    - entity/Student.java
    - controller/StudentController.java
    - service/StudentService.java
    - repository/StudentRepository.java
    ^ These components are used in order to define the workflow of the procject from launching the spring server, to connecting to the database, building the student object when accessing form the database, making changes to the fields, getting student infromation and updating or deleting data.

    In order to run this service simply have to run in your ide
    ```
    StudentDbApplication.java
    ```
    This will host the spring app into the port 8080 unless otherwise specified within your system due to other activities on your ports.

    Using postman, or a simple browser you can use the urls for testing

    ```
    http://localhost:8080/students <- GET
    http://localhost:8080/students <- POST WITH A BODY
    http://localhost:8080/students/11 <- GET WITH AN ID
    http://localhost:8080/students/11 <- POST WITH AN ID AND A BODY OF NEW VALUES FOR FIELDS
    http://localhost:8080/students/11 <- DELETE TO DELETE A STUDENT OBJECT SPECIFIED BY ID.
    ```


    The purpose of the students.sql file is for services depending on your ide, that don't initialize a database with an installation of mysql to your computer.

The reference diagram is based on the following provided image.

![Diagram](diagram.png)
