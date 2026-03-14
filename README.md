# Hospital Management System

Hospital Management System is a Java desktop application designed to
manage core hospital operations such as patient registration, room
allocation, appointment scheduling, and employee information.

The system provides an interface for hospital staff to manage patients
and hospital resources efficiently.

------------------------------------------------------------------------

# Features

-   Patient registration
-   Update patient details
-   Patient discharge
-   Room search and room availability tracking
-   Automatic room status update when patient is admitted
-   Appointment creation and management
-   View appointment records
-   Employee information management
-   Department and ambulance modules
-   Login system and reception dashboard

------------------------------------------------------------------------

# Tech Stack

-   Java
-   Java Swing (GUI)
-   JDBC
-   MySQL
-   IntelliJ IDEA
-   rs2xml (DbUtils)

------------------------------------------------------------------------

# Architecture Overview

The project is implemented as a **Java desktop application using Swing
for the user interface and JDBC for database communication**.

The application follows a simple layered structure.

## UI Layer

Implemented using **Java Swing**.\
Each screen of the application is represented by a separate class.

Examples:

-   `Login` -- authentication screen
-   `Reception` -- main dashboard
-   `NEW_PATIENT` -- patient registration
-   `Appointment` -- appointment creation
-   `ViewAppointments` -- appointment list

## Database Layer

Database communication is handled through the `Conn` class which:

-   establishes connection with the MySQL database
-   executes SQL queries
-   returns result sets to UI components

## Application Flow

1.  User logs into the system
2.  Reception dashboard provides access to hospital management modules
3.  New patients can be registered
4.  When a patient is admitted, the selected room becomes **Occupied**
5.  Appointments can be created and viewed
6.  Employee and patient records can be reviewed and updated

------------------------------------------------------------------------

# Project Structure

    src/
    └── hospital/
        └── management/
            └── system/
                ├── Login.java
                ├── Reception.java
                ├── Conn.java
                ├── NEW_PATIENT.java
                ├── update_patient_details.java
                ├── patient_discharge.java
                ├── ALL_Patient_Info.java
                ├── Room.java
                ├── SearchRoom.java
                ├── Appointment.java
                ├── ViewAppointments.java
                ├── Employee_info.java
                ├── Department.java
                └── Ambulance.java

------------------------------------------------------------------------

# Database Schema

The project uses **MySQL database** named:

    hospital_management_system

## Table: Patient_Info

Stores patient admission details.

  Column    Type      Description
  --------- --------- -------------------
  id_type   VARCHAR   patient ID type
  number    VARCHAR   patient ID number
  name      VARCHAR   patient full name
  gender    VARCHAR   patient gender
  disease   VARCHAR   diagnosis
  room_no   INT       assigned room
  time      VARCHAR   admission time
  deposit   VARCHAR   payment deposit

## Table: room

Stores hospital room information.

  Column         Type      Description
  -------------- --------- ----------------------
  room_no        INT       room number
  Availability   VARCHAR   Available / Occupied

## Table: appointment

Stores doctor appointment records.

  Column         Type      Description
  -------------- --------- --------------------
  id_type        VARCHAR   patient ID type
  number         VARCHAR   ID number
  patient_name   VARCHAR   patient name
  doctor_name    VARCHAR   doctor name
  department     VARCHAR   medical department
  time           VARCHAR   appointment time
  date           VARCHAR   appointment date
  phone          VARCHAR   patient phone

## Table: EMP_INFO

Stores hospital employee information.

  Column   Type      Description
  -------- --------- ----------------
  name     VARCHAR   employee name
  age      INT       employee age
  phone    VARCHAR   phone number
  salary   VARCHAR   salary
  gmail    VARCHAR   employee email

------------------------------------------------------------------------

# Example SQL Schema

``` sql
CREATE DATABASE hospital_management_system;
USE hospital_management_system;

CREATE TABLE room (
    room_no INT PRIMARY KEY,
    Availability VARCHAR(20)
);

CREATE TABLE Patient_Info (
    id_type VARCHAR(50),
    number VARCHAR(50),
    name VARCHAR(100),
    gender VARCHAR(20),
    disease VARCHAR(100),
    room_no INT,
    time VARCHAR(50),
    deposit VARCHAR(50)
);

CREATE TABLE appointment (
    id_type VARCHAR(50),
    number VARCHAR(50),
    patient_name VARCHAR(100),
    doctor_name VARCHAR(100),
    department VARCHAR(100),
    time VARCHAR(50),
    date VARCHAR(50),
    phone VARCHAR(30)
);

CREATE TABLE EMP_INFO (
    name VARCHAR(100),
    age INT,
    phone VARCHAR(30),
    salary VARCHAR(30),
    gmail VARCHAR(100)
);
```

------------------------------------------------------------------------

# Key Learning Outcomes

This project helped develop skills in:

-   Java Object-Oriented Programming
-   Building desktop interfaces using Swing
-   Integrating Java applications with MySQL
-   Writing SQL queries and CRUD operations
-   Structuring a multi-screen application
-   Implementing hospital workflow logic

------------------------------------------------------------------------

# Future Improvements

Possible improvements for the project:

-   Replace raw SQL with **PreparedStatement**
-   Move database credentials to configuration file
-   Improve exception handling
-   Separate UI and database logic into different layers
-   Add input validation
-   Introduce unit testing
-   Improve project structure

------------------------------------------------------------------------

# Author

**Vladyslav Kharkhalis**
Junior Java Developer
