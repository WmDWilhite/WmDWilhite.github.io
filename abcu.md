---
layout: default
title: ABCU Course Planner
permalink: /abcu/
---

<section markdown="1">
  
## Artifact Description

The planner was originally created as a requirement for CS-300 at SNHU. This is a C++ program that lets a user load course information from a csv file. The courses are organized via a hash table and can be searched or printed. I returned to this project and made several changes and upgrades. 

</section>

<section markdown="1">

## Original Artifact

The original application used a hash table with chaining to store course records. It supported loading course information from a CSV file, searching for individual courses, validating prerequisites, and displaying course information in an organized format.

</section>

<section markdown="1">

## Justification for Inclusion

I chose this project as it gave me a great chance to demonstrate an understanding of algorithms and data structures. One of the most important program enhancements was the addition of a binary search tree. I implemented the insertion and added performance measurements so that the two functions could be compared. Other improvements were the addition of course detection, course prerequisite validation, and improved csv file loading and error handling. I also had to add memory cleanup for the BST.  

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
  
## Reflection

Working with this artifact wasn't as difficult as I had anticipated. It was interesting to see how a program could be improved with more than new features. It took a moment for me to refresh myself on the original code so that the new functionality wouldn't interfere with what was already established. One of the biggest challenges was implementing the Binary Search Tree and making sure it worked alongside the existing Hash Table. 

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

I believe I made good progress toward meeting the course outcomes I identified, which included outcomes 3, 4, and 5. The enhancements allowed me to demonstrate my ability to work with different data structures, implement searching algorithms, evaluate performance, and improve the reliability of an existing program. I also gained more experience testing code and correcting problems that came up during development. I don't think I need to make any major changes to my original outcome-coverage plan. Outcomes 1 and 2 were not directly addressed by this enhancement. 

</section>

<section markdown="1">
  
## Source Code and Artifact Files

The enhanced ABCU Course Planner project includes its C++ source code, course data file, documentation, and a ZIP archive.

- [View C++ Source Code](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/ProjectTwo.cpp)
- [View Course Data](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/courses.csv)
- [View Project README](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/README.md)
- [Download ABCU Course Planner (ZIP)](https://raw.githubusercontent.com/WmDWilhite/WmDWilhite.github.io/main/artifacts/abcu-course-planner/ABCUCoursePlanner.zip)
- [View the Original Files (ZIP)](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/abcu-course-planner/OriginalABCUCoursePlanner.zip)
- [View Original Files](https://github.com/WmDWilhite/WmDWilhite.github.io/tree/main/artifacts/abcu-course-planner/originalFiles)

</section>
---
[← Return to ePortfolio Home]({{ '/' | relative_url }})
