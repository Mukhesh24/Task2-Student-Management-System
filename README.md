# Student Record Management System (CLI)

A robust, premium console-based CRUD (Create, Read, Update, Delete) system developed in Java to manage student records in-memory.

## Features
- **Comprehensive CRUD Operations**:
  - **Create**: Add new students with unique IDs, names, ages, departments, and marks.
  - **Read**: View all students dynamically printed in a polished ASCII table, or query a single student by ID.
  - **Update**: Selectively update specific fields (Name, Age, Department, Marks). Pressing `ENTER` on any field skips updating it, keeping the original value.
  - **Delete**: Safely delete a student record by ID, protected by an interactive confirmation prompt.
- **Academic Grading System**: Automatically calculates letter grades (`A`, `B`, `C`, `D`, `E`, `F`) based on the student's numeric marks.
- **Robust Console Validation**: Graces the CLI with resilient input checking (prevents crashes from blank values, negative IDs, invalid decimal formats, or duplicate student IDs).
- **Statistical Analytics**: Offers instant reporting on the class average, top performer, lowest performer, and passing percentage.
- **Prepopulated Data**: Comes built-in with sample records so you can test CRUD functions instantly.

---

## File Structure
- `Student.java`: An encapsulated data class storing student details and computing grade letters.
- `StudentRecordManagement.java`: The main CLI execution loop containing custom validation helpers and CRUD functions.

---

## How to Run

### Prerequisite
Ensure you have the Java Development Kit (JDK) installed and configured on your system path.

### 1. Compile the Source Code
Open your terminal inside this folder and run:
```bash
javac Student.java StudentRecordManagement.java
```

### 2. Run the Application
Execute the compiled main class:
```bash
java StudentRecordManagement
```

---

## Technical Specifications
- **Data Structure**: Uses a standard Java `ArrayList<Student>` for dynamic in-memory record storage.
- **Calculated Grading Scale**:
  - `Marks >= 90.0` $\rightarrow$ `A`
  - `Marks >= 80.0` $\rightarrow$ `B`
  - `Marks >= 70.0` $\rightarrow$ `C`
  - `Marks >= 60.0` $\rightarrow$ `D`
  - `Marks >= 50.0` $\rightarrow$ `E`
  - `Marks <  50.0` $\rightarrow$ `F` (Fail threshold: `< 40.0` for class pass percentage metrics)
