---
layout: default
title: Grazioso Salvare Dashboard
permalink: /grazioso/
---

<section markdown="1">
  
## Artifact Description

 The Grazioso Salvare Dashboard was developed in CS-340 Client/Server Development. The application is designed to help Grazioso Salvare identify dogs that qualify for different types of rescue missions. The program uses a MongoDB database to store records and utilizes a Python-based dashboard to display information through an interactive table, pie chart, and geographical map. I revisited this project and made several enhancements to its portability, database connectivity, and functionality. 

</section>

<section markdown="1">
  
## Original Artifact

The original project was developed in a preconfigured virtual environment and connected to a MongoDB database containing animal shelter records. It included a Python CRUD module and an interactive dashboard with filtering and visualization functionality.

</section>

<section markdown="1">

## Justification for Inclusion

I chose the artifact to show my experiences in software development, creating applications, and database management. This project also illustrated that I can present information in a useful and interactive format. The project combines MongoDB, Python, and Dash to create an application that can filter, retrieve, and display animal records on specific rescue requirements. The original app had a good foundation but required a preconfigured development environment. One of the primary enhancements here was the migration of the application to run independently on my local device.  I used MongoDB, established the database connection, and rebuilt the database so that the app could operate in a new environment. 

I also improved the functionality by updating the animal records to include age information in weeks. This allowed the existing rescue filters to evaluate age requirements. I corrected the map. It had to be changed to reference the appropriate latitude and longitude fields from the database instead of the original column positions. The application was already updated to use the standalone Dash framework and had to correct the dashboard layout.  

The finished application successfully displays animal records through an interactive data table, a pie chart showing breed distribution, and a geographical map showing animal locations. These components demonstrate my ability to develop, modify, troubleshoot, and improve software while maintaining the original purpose of the application. 

</section>

<section markdown="1">
  
## Code Review Findings

The original project depended on a preconfigured development environment and database setup. This created a challenge when attempting to work with the application outside its original environment. The enhancement process focused on making the project operate in a standalone local environment, restoring database connectivity, and resolving issues involving dataset imports and dashboard functionality.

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

The enhancement of this artifact led me to a better understanding of how database-driven applications operate outside of a preconfigured development environment. I found that making the application run locally was the biggest challenge. I had to install different required packages for Python, configure MongoDB, and resolve errors that arose during testing. I also had to adapt the dashboard to work with the updated database structure. The original code was mostly based off column positions that didn't match available data. I also had to address missing file instances and update sections of the dashboard layout. This project helped me improve my skills at troubleshooting Python errors and working with existing software.   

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

I believe I met the progress requirements I planned for this artifact. My planned outcome coverage focused on outcomes 2, 3, 4, and 5. The enhancements illustrated my ability to apply computing tools and techniques to solve practical problems. The migration of the app to a local environment showed that I can configure software dependencies, establish a MongoDB connection, and troubleshoot any connectivity issues. The rebuilding of the database and modification of the dashboard required an understanding of how info is stored, filtered, retrieved, and displayed. I do not have any major changes to my original outcome-coverage plans. Outcome 1 was also met through this enhancement. The Grazioso Salvare Dashboard supports organizational decision-making by providing users with an accessible way to search, filter, and analyze animal shelter records.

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
- [Download Original Grazioso Salvare Project (ZIP)](https://raw.githubusercontent.com/WmDWilhite/WmDWilhite.github.io/main/artifacts/Grazioso%20Salvare/CS-340-main.zip)
- [View Original Dashboard Notebook](https://github.com/WmDWilhite/WmDWilhite.github.io/blob/main/artifacts/Grazioso%20Salvare/originalFiles/ProjectTwoDashboard.ipynb)

---
</section>

[← Return to ePortfolio Home]({{ '/' | relative_url }})
