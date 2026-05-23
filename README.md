# 🚦 Traffic Light Simulator

A Java-based traffic management system that simulates a real-world road junction traffic light controller. Built as a graduate project for the Hyperskill Java Developer course.

## About

This program simulates a traffic light system for a road junction where multiple roads converge. The system manages which road is open or closed at any given time, cycling through roads at a user-defined interval using a circular queue.

## Features

- Add and delete roads dynamically
- Circular queue-based road management
- Real-time system monitoring with live countdowns
- Multithreaded — background thread handles timing while main thread handles user input
- Input validation with error handling
- Menu-driven interface

## How It Works

1. On startup, the user sets the **number of roads** and the **interval** (in seconds) for each road to stay open
2. Roads are added to a circular queue
3. The road at the **front of the queue is open**, all others are closed
4. Every `interval` seconds, the front road moves to the rear and the next road opens
5. The system view shows each road's state and time remaining in real time

## How to Run

1. Clone the repository:
```
git clone https://github.com/Dev-narayan01/Traffic-Light-Simulator.git
```

2. Open the project in IntelliJ IDEA

3. Run `src/main.java`

## Usage

```
Welcome to the traffic management system!
Input the number of roads: 4
Input the interval: 8

Menu:
1. Add road
2. Delete road
3. Open system
0. Quit
```

After adding roads and opening the system:
```
! 10s. have passed since system startup !
! Number of roads: 4 !
! Interval: 8 !
! Press "Enter" to open menu !
Road "First" will be open for 6s.
Road "Second" will be closed for 6s.
Road "Third" will be closed for 14s.
Road "Fourth" will be closed for 22s.
```

## Concepts Used

- Java Multithreading (`Thread`, daemon threads)
- Circular Queue (array-based)
- Input validation and exception handling
- State management with shared static variables

## Author

[Dev-narayan01](https://github.com/Dev-narayan01)
