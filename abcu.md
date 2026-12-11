---
layout: default
title: ABCU Course Planner
permalink: /abcu/
---

<section markdown="1">
  
## Artifact Description

The ABCU Course Planner was originally developed in CS-300, Data Structures and Algorithms Analysis and Design. This C++ application loads course information from a CSV file, organizes course records using a hash table, validates prerequisites, and allows users to search for and display course information.

The original project demonstrates data structures, algorithmic problem-solving, file processing, and the organization of information within a software application.

</section>

<section markdown="1">

## Original Artifact

The original application used a hash table with chaining to store course records. It supported loading course information from a CSV file, searching for individual courses, validating prerequisites, and displaying course information in an organized format.

</section>

<section markdown="1">

## Justification for Inclusion

I selected this artifact because it demonstrates my understanding of data structures and algorithms and how they can be applied to practical software development problems.

The application provided an opportunity to work with hash tables, binary search trees, searching algorithms, file processing, and prerequisite validation. Enhancing the application allowed me to explore different approaches to organizing and retrieving information while considering performance and data integrity.

</section>

<section markdown="1">
  
## Code Review Findings

The code review identified opportunities to improve the application's handling of course data and prerequisite relationships. It also provided an opportunity to introduce an additional data structure and compare its search performance with the existing hash table implementation.

Other areas for improvement included handling invalid input files, identifying duplicate course numbers, reporting missing prerequisites, and supporting consistent case-insensitive searches.

</section>

<section markdown="1">

## Enhancements Implemented

The following enhancements were completed:

- Added a binary search tree (BST) implementation alongside the existing hash table.
- Implemented course searching using both data structures.
- Added runtime measurements to compare hash table and BST search performance.
- Added duplicate course-number detection.
- Improved prerequisite validation to identify missing prerequisite courses.
- Improved file-loading validation so an unsuccessful file open does not produce a false success message.
- Added case-insensitive handling for course numbers and CSV filenames.
- Tested valid course data, invalid files, duplicate records, missing prerequisites, and search functionality.

These changes improved the application's data validation, error handling, and ability to compare different data structures.

</section>

<section markdown="1">
  
## Runtime Performance Analysis

To evaluate the two data structures, I performed search tests using 10,000,000 searches. The following measurements are from one test run and are expressed in nanoseconds per search.

| Course | Hash Table | Binary Search Tree |
|---|---:|---:|
| MATH201 | 157.079 ns | 38.022 ns |
| CSCI100 | 221.311 ns | 269.233 ns |
| CSCI400 | 223.724 ns | 272.034 ns |

The results demonstrate that neither data structure was consistently faster for every course tested. The binary search tree performed better for MATH201, while the hash table performed better for CSCI100 and CSCI400.

These results reinforced the importance of evaluating data structures based on actual application requirements rather than assuming one implementation will always provide the best performance. Runtime measurements can also vary between test runs and system conditions.

</section>

<section markdown="1">
  
## Reflection

Enhancing the ABCU Course Planner strengthened my understanding of how data structures affect application behavior and performance. Implementing a binary search tree alongside the original hash table allowed me to compare two approaches to storing and retrieving course information.

One challenge was ensuring that the new data structure worked correctly with the existing course information and search functionality. I also needed to improve input validation so that invalid files, duplicate course records, and missing prerequisites were handled appropriately.

Testing was an important part of this process. I used different course files and search scenarios to verify that the application behaved correctly. Comparing search times also helped me understand that performance depends on the data structure, the data being searched, and the characteristics of the application.

Through this enhancement process, I improved my skills in C++, data structures, algorithm analysis, debugging, file processing, and software testing.

</section>

<section markdown="1">
  
## Skills Demonstrated

- C++ Programming
- Hash Tables and Binary Search Trees
- Algorithm Design and Analysis
- Runtime Performance Measurement
- CSV File Processing
- Data Validation and Integrity
- Searching and Sorting
- Debugging and Software Testing

</section>

<section markdown="1">
  
## Course Outcomes Supported

**Outcome 3:** Applied algorithmic principles and evaluated the performance trade-offs between hash tables and binary search trees.

**Outcome 4:** Used C++ programming techniques, data structures, and development tools to improve an existing software application.

</section>

<section markdown="1">
  
## Source Code and Artifact Files

The enhanced ABCU Course Planner project includes its C++ source code, course data file, documentation, and a ZIP archive.

- [View C++ Source Code](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/ProjectTwo.cpp)
- [View Course Data](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/courses.csv)
- [View Project README](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/README.md)
- [Download ABCU Course Planner (ZIP)](https://raw.githubusercontent.com/WmDWilhite/WmDWilhite.github.io/main/artifacts/abcu-course-planner/ABCUCoursePlanner.zip)

</section>
---
[← Return to ePortfolio Home]({{ '/' | relative_url }})
