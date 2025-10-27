![Java](https://img.shields.io/badge/language-Java-blue)
![License](https://img.shields.io/badge/license-MIT-green)
![Status](https://img.shields.io/badge/status-Completed-brightgreen)

# ✈️ Flight Seat Reservation System

A console-based Java program that allows users to reserve, delete, and manage flight seats. Data is stored in a text file (`passenger.txt`) for persistence.

---

## 🖥️ Features

- Read reserved seats from a file.
- Reserve a new seat.
- Delete a reserved seat.
- Delete all reserved seats.
- Update file data.
- Display flight seat map.

---

## 📋 Screenshots

### 1. Main Menu
Show the program’s menu options after starting the application.  
![Main Menu](images/main_menu.png)

### 2. Reserve a Seat
Show entering a seat number and passenger name successfully.  
![Reserve Seat](images/reserve_seat.png)

### 3. Delete a Seat
Show deleting a reserved seat.  
![Delete Seat](images/delete_seat.png)

### 4. Seat Map
Show the full seat map with reserved and empty seats.  
![Seat Map](images/seat_map.png)

---

## ⚙️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/abdallahabed/uni-java-flight-reservation.git
````

2. Open the project in Eclipse or any Java IDE.
3. Make sure `passenger.txt` is in the project root (or it will be created automatically).
4. Run `Flight.java`.
5. Follow the menu options in the console.

---

## 🛠️ Technologies Used

* Java SE
* Console-based Java application
* File handling with `java.io`

---

## 📂 Project Structure

```
FlightSeatReservation/
│
├─ src/
│  ├─ Flight.java
│  ├─ Seat.java
│  ├─ Passenger.java
│  ├─ Ready.java
│  └─ Test.java
│
├─ passenger.txt
└─ README.md
```

---

## ✅ Notes

* Seats are arranged as a ragged array: first 3 rows have 2 seats each; the rest have 4 seats.
* Seat numbers follow the format `A1`, `C1`, `D4`, etc.
* Enter valid seat numbers only; invalid entries will prompt a retry.

```

