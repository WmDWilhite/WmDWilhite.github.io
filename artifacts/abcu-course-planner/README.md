# ABCU Course Planner

## Project Overview

The ABCU Course Planner is a C++ application originally developed for Southern New Hampshire University's CS-300: Data Structures and Algorithms Analysis and Design course.

The application reads course information from a CSV file, stores course records in data structures, validates prerequisite relationships, and allows users to search for and display course information.

This project was enhanced as part of the CS-499 Computer Science Capstone to demonstrate improved data validation, algorithm analysis, and data structure implementation.

## Features

- Loads course information from a CSV file.
- Stores and searches course records using a hash table with chaining.
- Implements a Binary Search Tree (BST) for an additional search approach.
- Validates prerequisite relationships.
- Reports missing prerequisites.
- Detects duplicate course numbers.
- Supports case-insensitive course searches and file handling.
- Checks file-loading errors to prevent false success messages.
- Compares hash table and BST search performance.

## Data Structures and Algorithms

The application uses two data structures:

**Hash Table:** Uses chaining to store course records and support efficient lookups.

**Binary Search Tree:** Organizes course records by course number and provides an alternative search implementation.

The enhanced application includes runtime measurements comparing searches performed with both structures. Results demonstrate that performance can vary depending on the course being searched and the data structure used.

## Capstone Enhancements

The following improvements were implemented:

1. Added a Binary Search Tree alongside the original hash table.
2. Added runtime performance comparisons.
3. Improved prerequisite validation and missing-prerequisite reporting.
4. Added duplicate course-number detection.
5. Corrected file-loading validation.
6. Improved case-insensitive course and filename handling.
7. Tested valid and invalid input conditions.

## Project Files

- `ProjectTwo.cpp` — Main C++ application source code.
- `courses.csv` — Sample course data used by the application.
- `ABCUCoursePlanner.zip` — Downloadable project archive.

## Running the Application

1. Download or clone this project repository.
2. Open the project source file in a C++ development environment, such as Visual Studio.
3. Make sure `courses.csv` is available in the location expected by the application.
4. Build and run the application.
5. Follow the application's menu options to load course data and search for courses.

## Testing

Testing included:

- Loading a valid CSV file.
- Attempting to load a file that does not exist.
- Checking for duplicate course numbers.
- Testing missing prerequisite reporting.
- Searching for courses using different letter cases.
- Comparing hash table and BST search performance.

## Technologies Used

- C++
- Visual Studio
- CSV file processing
- Hash tables
- Binary Search Trees
- Algorithm analysis and runtime measurement

## Course

Southern New Hampshire University  
CS-300: Data Structures and Algorithms Analysis and Design  
CS-499: Computer Science Capstone

## Author

William Wilhite
