# Hotel Room Booking System (Java)

A menu-driven console application built in Java to manage multi-floor hotel room reservations, checkouts, occupancy tracking, and revenue calculation.

## Features
* **Multi-Floor Room Grid:** Models a 10-floor, 26-rooms-per-floor (`0A`–`9Z`) layout using a 2D array with `O(1)` ASCII coordinate indexing (`floor = roomID.charAt(0) - '0'`, `room = roomID.charAt(1) - 'A'`).
* **Room Booking & Checkout:** Assigns rooms to customers, blocks double-booking on occupied rooms, and resets room status upon checkout.
* **Real-Time Tracking:** Tracks total coins/revenue collected and active occupancy counts across sessions.
* **Room & Customer Lookup:** Supports full room status grids, booked-only summaries, instant availability checks, and customer lookup by Room ID.
* **Input Validation:** Guards against `null`, malformed lengths, and out-of-range floor/room characters.

## Tech Stack
* **Language:** Java (Core Java, `java.util.Scanner`)
* **Concepts:** 2D Arrays, ASCII Character Indexing, State Management, Input Validation

## How to Run
1. Compile the source file:
   ```bash
   javac Solution.java
   ```
2. Run the application:
   ```bash
   java Solution
   ```

## Sample Usage
```text
Choose an option: 1
6I
indu
Room6I booked sucessfully indu.

Choose an option: 7
6I
Room is already booked
```
