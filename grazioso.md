---
layout: default
title: Grazioso Salvare Dashboard
permalink: /grazioso/
---

<section markdown="1">
  
## Artifact Description

The Grazioso Salvare Dashboard was originally developed in CS-340, Client/Server Development. This application uses Python, MongoDB, and Dash to provide an interactive dashboard for viewing and filtering animal shelter data.

The project demonstrates database integration, CRUD operations, data management, and data visualization. Users can select different rescue categories and view corresponding animal records and visual information.

</section>

<section markdown="1">
  
## Original Artifact

The original project was developed in a preconfigured virtual environment and connected to a MongoDB database containing animal shelter records. It included a Python CRUD module and an interactive dashboard with filtering and visualization functionality.

</section>

<section markdown="1">

## Justification for Inclusion

I selected this artifact because it demonstrates my ability to work with databases and connect database functionality to a user-facing application.

The project combines Python programming, MongoDB database operations, data filtering, and interactive visualization. Enhancing the project gave me an opportunity to rebuild its development environment, restore its dataset, and improve the reliability of its dashboard functionality.

</section>

<section markdown="1">
  
## Code Review Findings

The original project depended on a preconfigured development environment and database setup. This created a challenge when attempting to work with the application outside its original environment.

The enhancement process focused on making the project operate in a standalone local environment, restoring database connectivity, and resolving issues involving dataset imports and dashboard functionality.

</section>

<section markdown="1">

## Enhancements Implemented

The following enhancements were completed:

- Established a standalone local Python development environment.
- Installed and configured a local MongoDB database.
- Restored the animal shelter dataset into the local `aac` database and `animals` collection.
- Corrected CSV import handling to properly recognize the dataset's column headers.
- Created and ran an age-update script to populate age information in the dataset.
- Connected the dashboard to the active `animal_shelter.py` CRUD module.
- Verified the rescue category filters for Water Rescue, Mountain/Wilderness Rescue, and Disaster/Tracking.
- Corrected the dashboard's map data handling to use the appropriate latitude and longitude fields.
- Resolved dependency and startup issues.
- Verified that the dashboard's data table, map, and pie chart function correctly.

These improvements allowed the dashboard to operate in a local environment without depending on the original preconfigured environment.

</section>

<section markdown="1">
  
## Reflection

Enhancing the Grazioso Salvare Dashboard required me to work through several challenges involving database configuration, data restoration, Python dependencies, and dashboard functionality.

One of the most significant challenges was rebuilding the development environment after losing access to the original preconfigured environment. I installed and configured MongoDB locally, restored the dataset, and corrected problems with the CSV import process. I also had to troubleshoot dashboard issues involving database connectivity, missing dependencies, and map data handling.

This process strengthened my understanding of how databases, backend application logic, and user interfaces work together. It also reinforced the importance of testing each component after making changes to an application.

Through this project, I improved my skills in Python, MongoDB, CRUD operations, database configuration, data visualization, troubleshooting, and application development.

</section>

<section markdown="1">
  
## Skills Demonstrated

- Python Programming
- MongoDB Database Management
- CRUD Operations
- Database Connectivity
- CSV Data Processing
- Data Validation and Management
- Interactive Dashboard Development
- Data Filtering and Visualization
- Debugging and Troubleshooting

</section>

<section markdown="1">
  
## Course Outcomes Supported

**Outcome 2:** Communicated technical information through project documentation and the presentation of dashboard functionality.

**Outcome 4:** Used Python, MongoDB, and development tools to rebuild and improve an existing application.

</section>

<section markdown="1">
  
## Source Code and Artifact Files

The enhanced Grazioso Salvare project includes the dashboard, CRUD module, dataset, supporting scripts, and project documentation.

- [View Dashboard Source Code](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/ProjectTwoDashboard.py)
- [View Active CRUD Module](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/animal_shelter.py)
- [View Age Update Script](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/update_ages.py)
- [View Dataset](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/aac_shelter_outcomes.csv)
- [View Dashboard Notebook](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/ProjectTwoDashboard.ipynb)
- [View Alternate CRUD Module](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/CRUD_Python_Module.py)
- [Download Grazioso Salvare Project (ZIP)](https://raw.githubusercontent.com/WmDWilhite/WmDWilhite.github.io/main/artifacts/Grazioso%20Salvare/Grazioso%20Project-GitHub.zip)

---
</section>

[← Return to ePortfolio Home]({{ '/' | relative_url }})
