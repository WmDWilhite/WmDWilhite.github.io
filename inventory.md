---
layout: default
title: Inventory Tracker Application
permalink: /inventory/
---

<section markdown="1">

## Artifact Description

​​The artifact I selected for this​ section of the ePortfolio is my Inventory Tracker Android application. This artifact was originally built as a requirement for the CS-360 ​course at SNHU​. This application ​allows users to​ keep track of a database ​inventory by adding​, removing, ​editing​, or ​deleting items​. I am uncertain of the exact timeframe in which the application was originally coded. The application was uploaded to a GitHub repository on Aug. 19, 2026.  

</section>

<section markdown="1">

## Original Artifact

The original application supported account creation, login functionality, inventory management, SQLite database operations, and SMS permission functionality. Its database stored user and inventory information, allowing users to manage records through the mobile application.

</section>

<section markdown="1">

## Justification for Inclusion

This artifact was chosen as ​it demonstrates my​ experience in the world of mobile application development. The tracker application is an opportunity to show that my programming skills have improved throughout my education. This project held great potential for looking back at an original code, identifying the areas where it could be improved in regard to organization, functionality, and usability.  

During the enhancement, I refactored parts of the application to create code that was easier to maintain. I added better input validation and exception handling. I improved the inventory management features through the addition of search and filtering options. One major improvement was the addition of an inventory reporting feature that displays totals, quantities, and in-stock information. A low-stock identification and alert system was also added to help users recognize when inventory is lacking.  

These improvements are a demonstration of ​my ability to work with​ ​databases​, maintain, and organize existing code. The changes also improved the overall usability of the application. They are an illustration that software development is more than making an application work. Testing must be performed at every step to make certain that the code is functional. Best coding practices must be used to make sure that it is readable and useable by anyone that wishes to work on it in the future.  

</section>

<section markdown="1">

## Code Review Findings

The original application provided a functional foundation for inventory management. The code review identified opportunities to improve how users searched and filtered inventory, monitored stock levels, and viewed inventory information. Additional opportunities included strengthening input validation, improving error handling, and expanding the application's reporting capabilities.

</section>

<section markdown="1">

## Enhancements Implemented

I enhanced the application by adding functionality that makes inventory management more useful and reliable. The completed improvements include:

- Search functionality using item names and descriptions.
- Inventory filtering by all items, in-stock items, and out-of-stock items.
- Alphabetical sorting of inventory records.
- Input validation to prevent invalid inventory quantities, including negative values.
- Low-stock monitoring that identifies items with quantities of three or fewer.
- An inventory report displaying total items, total quantities, and stock status.
- Improved database error handling and logging.

These enhancements improve the application's usability, reliability, and ability to provide useful inventory information to its users.

</section>

<section markdown="1">

## Reflection

​​One of the biggest things I learned​ while completing the enhancements to this program was that it is very important to understand the existing code before attempting to modify it. Inline comments are extremely beneficial. When I originally created this application for my previous class, I mainly focused on functionality and working features. Looking at the code during the enhancement process was different because I had to consider how the code could be better organized and maintained. Making improvements without breaking the original functionality was also difficult in some places.  

I also gained some experience understanding the ways that different parts of an application work together. I am in a full stack development class right now, and those lessons were closely aligned with the changes I made to this artifact. For example, adding the filters and searching functions to the application required changes to the database methods as well as InventoryListActivity. The addition of the reporting feature required retrieving information from the database and displaying it in the applications screens. This was an excellent lesson on how changes in one part of an application work in other parts of the application.  

The enhancements to this artifact helped me to become better acquainted with working on existing code and altering it, rather than building something new. The project also showed me that software development can be an ongoing process.  

</section>

<section markdown="1">

## Skills Demonstrated

- Object-Oriented Programming and Software Design
- Android Mobile Application Development
- SQLite Database Integration and Management
- Search, Filtering, and Sorting
- Input Validation and Data Integrity
- Error Handling and Logging
- Software Testing and Debugging
- User Interface and User Experience Improvements

</section>

<section markdown="1">

## Course Outcomes Supported

Working with this program met outcomes 2, 3, 4, and 5. I worked on ​improving the application's​ software design, modifying the original code, maintaining usability, and implementing new usable functions. The refactorization of the database code and the improvement of the input validation ​gave me a better​ ​understanding of how important it is to​ write reliable and maintainable software. Outcome 1 was not met by this project. The addition of filtering, search, inventory reporting, and low-stock alerts were ​a good opportunity to​ apply programming knowledge ​to an​ existing application

</section>

<section markdown="1">

## Source Code and Artifact Files

The enhanced Inventory Tracker application includes Java source files, Android XML layouts, application resources, and configuration files. These files are available for direct review on GitHub.

- [View Java Source Code](https://github.com/WmDWilhite/WmDWilhite.github.io/tree/main/artifacts/inventory-tracker/com/example/inventorytracker)
- [View Android Layout Files](https://github.com/WmDWilhite/WmDWilhite.github.io/tree/main/artifacts/inventory-tracker/layout)
- [View Android Values and Theme Resources](https://github.com/WmDWilhite/WmDWilhite.github.io/tree/main/artifacts/inventory-tracker/values)
- [View Complete Inventory Tracker Repository](https://github.com/WmDWilhite/WmDWilhite.github.io/tree/main/artifacts/inventory-tracker)
- [View Android Manifest](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/inventory-tracker/AndroidManifest.xml)
- [Download Enhanced Inventory Tracker (ZIP)](https://github.com/WmDWilhite/WmDWilhite.github.io/raw/refs/heads/main/artifacts/inventory-tracker/InventoryTracker_Mod3.zip)
- [Download original Files (ZIP)](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/inventory-tracker/CS-360-main.zip)
- [View Original Files](https://github.com/WmDWilhite/WmDWilhite.github.io/tree/main/artifacts/inventory-tracker/originalFiles)

</section>

[← Return to ePortfolio Home]({{ '/' | relative_url }})
