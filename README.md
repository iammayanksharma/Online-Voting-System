# Online Voting System

## Overview
This project is a console-based Online Voting System implemented in Java. It allows users to register as voters, securely login, cast their vote for nominated candidates, and view the election results. The system ensures each voter can cast only one vote and supports basic administrative functions like candidate management.

## Features
- Voter registration with unique ID and password
- Secure voter login authentication
- Single vote casting per registered voter
- Candidate listing and vote tallying
- Real-time result display
- Logout functionality

## Technologies/Tools Used
- Java (JDK 8 or higher)
- Console input/output for interaction
- Java Collections Framework (HashMap, LinkedHashMap)
- Any Java IDE for development and execution (e.g., IntelliJ IDEA, Eclipse)

## Steps to Install & Run the Project
1. Ensure Java JDK is installed on your machine. You can download it from [Oracle](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html).
2. Download or clone the project source code.
3. Open the project in your favorite Java IDE or use a text editor and command line.
4. Compile the `OnlineVotingSystem.java` file:
    ```
    javac OnlineVotingSystem.java
    ```
5. Run the compiled program:
    ```
    java OnlineVotingSystem
    ```
6. Follow the on-screen menu to register, login, vote, view results, and logout.

## Instructions for Testing
- Test voter registration with unique and duplicate IDs.
- Test login with correct and incorrect passwords.
- Test voting functionality ensuring a voter cannot vote twice.
- Test vote count accuracy by voting for different candidates.
- Test the result display for correctness after multiple votes.
- Test logout and login switch flows.

---

This README provides an overview and instructions to set up and test the basic console-based online voting application in Java. You can extend and integrate this project with a database and user interface for a full-fledged system.
