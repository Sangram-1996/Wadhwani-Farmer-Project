# Wadhwani-Farmer-Project

This project is a Spring Boot 2.7.2 application designed to help organizations like the Wadhwani Institute for AI provide localized support to small-holder farmers. It automates the process of translating farmer names and details into regional Indian languages (Hindi, Marathi, Telugu, and Punjabi) using the Google Cloud Translate API.

🚀 Features
CSV Batch Processing: Upload a list of farmers in English and automatically generate translations.

Automated Translation: Integrated with Google Cloud Translate SDK.

Localized API: Retrieve data in specific languages (hi, mr, te, pa) via clean DTOs.

Decoupled Architecture: Clean separation of concerns using Controller, Service, and Repository layers.

In-Memory Storage: Uses H2 Database for rapid development and testing.

🛠️ Technology Stack
Java: 11

Framework: Spring Boot 2.7.2

Database: PostgreSql

ORM: Spring Data JPA

API: Google Cloud Translate SDK

Utilities: Lombok, OpenCSV

📋 Prerequisites
Java 11 installed.

Maven installed.

A Google Cloud Service Account Key (JSON file) with the "Cloud Translation API" enabled.

⚙️ Setup and Configuration
1. Configure the API Key
Save your Google Cloud JSON key to a secure location on your machine. Open src/main/resources/application.properties and provide the absolute path:

2. Build and Run
Open your terminal in the project root and run:

The application will start on http://localhost:8080.

📡 API Endpoints

POST API : http://localhost:8085/api/farmers/upload
🧪 How to Test
Step 1: Prepare a CSV
Create a file named farmers.csv with the following format:

Step 2: Upload via Postman
Set method to POST.

URL: http://localhost:8080/api/farmers/upload.

Go to the Body tab → form-data.

Key: file, Type: File, Value: Select your farmers.csv.

Click Send.

GET API : http://localhost:8085/api/farmers/mr in your browser to see the Marathi translations.
