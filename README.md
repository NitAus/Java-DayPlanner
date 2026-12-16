 # DayPlanner – Java Swing Application

A desktop application developed in Java that allows users to organize, manage, and search daily activities through a graphical user interface.

## Overview

DayPlanner was developed as part of **Object-Oriented Programming** at the University of Guelph.

The application uses Java Swing to provide an interactive interface for managing activities. It demonstrates object-oriented programming, inheritance, polymorphism, exception handling, collections, and file management.

## Screenshots

### Welcome Screen
<img src="screenshots/welcome.png" width="550" alt="DayPlanner Welcome Screen">

### Add Activity
<img src="screenshots/add-activity.png" width="550" alt="DayPlanner Add Activity Screen">

### Search Activities
<img src="screenshots/search.png" width="550" alt="DayPlanner Search Activities Screen">

## Technologies Used

- **Java** – Application development
- **Java Swing / AWT** – Graphical user interface
- **Object-Oriented Programming** – Inheritance, encapsulation, and polymorphism
- **ArrayList** – Dynamic activity storage
- **HashMap** – Keyword-based search indexing
- **File I/O** – Loading and saving activities
- **Exception Handling** – Input validation and error management

## Features

### Activity Management
- Add home, school, and other activities.
- Enter activity titles, start times, end times, and comments.
- Specify locations for other activities.
- Validate user input and display error messages.

### Search Functionality
- Search activities using title keywords.
- Filter activities by date and time range.
- Filter by activity type.
- Display matching activities in a scrollable results area.

### Graphical User Interface
- Welcome screen with navigation menu.
- Activity entry form with dropdown selection.
- Add and Reset buttons.
- Search interface with optional filters.
- Scrollable text areas for messages and results.

### File Management
- Load existing activities from a text file.
- Save activities when exiting the application.
- Preserve activity information between sessions.

## How to Run

### Requirements
- Java JDK
- Terminal or Java-compatible IDE

### Compile

From the directory containing the `dayplanner` folder:

```bash
javac dayplanner/*.java
```

### Run

```bash
java dayplanner.DayPlannerGUI
```

To load activities from a specific file:

```bash
java dayplanner.DayPlannerGUI activities.txt
```

## Object-Oriented Design

The application uses an `Activity` superclass with three specialized subclasses:

- `HomeActivity` – Activities performed at home.
- `SchoolActivity` – School-related activities.
- `OtherActivity` – Activities with a specified location.

Inheritance and polymorphism allow different activity types to share common functionality while maintaining their own characteristics.

## What I Learned

Through this project, I gained practical experience with:

- Developing desktop applications using Java Swing.
- Designing class hierarchies using inheritance.
- Applying polymorphism and encapsulation.
- Using `ArrayList` and `HashMap` for data management.
- Implementing file reading and writing.
- Handling exceptions and validating user input.
- Organizing a multi-class Java application.

