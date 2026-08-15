# TruVerify – Secure KYC Verification System

TruVerify is a secure Java-based KYC verification system that streamlines customer identity verification using **Apache Struts 2, Java, MySQL, face recognition, encryption, and multi-channel notifications**.

## Overview

TruVerify provides a centralized platform for customer registration, KYC submission, identity verification, and secure handling of customer information. The system also supports automated notifications and scheduled background operations.

## Key Features

* Secure user registration and login
* Customer KYC submission and verification
* Face recognition-based identity verification
* AES encryption and sensitive-data masking
* BCrypt password hashing
* Email notifications
* SMS and WhatsApp notifications using Twilio
* PDF generation
* Scheduled and reschedulable background tasks
* MySQL database integration

## Technologies Used

| Category         | Technologies                      |
| ---------------- | --------------------------------- |
| Backend          | Java, Apache Struts 2             |
| Frontend         | JSP, HTML, CSS, JavaScript        |
| Database         | MySQL                             |
| Face Recognition | face-api.js                       |
| Security         | AES Encryption, BCrypt            |
| Notifications    | Email, SMS, WhatsApp, Twilio      |
| Scheduling       | Quartz Scheduler                  |
| Libraries        | iTextPDF, Apache Commons |

## Project Structure

```text
TruVerify/
├── src/main/java/com/truverify/
│   ├── action/          # Struts actions
│   ├── dao/             # Database access layer
│   ├── model/           # Application models
│   ├── notification/    # Notification components
│   ├── queue/           # Notification queue
│   ├── scheduler/       # Scheduled jobs
│   ├── service/         # Email, SMS & WhatsApp services
│   └── util/            # Security, DB & utility classes
│
├── src/main/resources/
│   ├── struts.xml
│   └── config.properties.example
│
└── web/
    ├── css/             # Application styles
    ├── images/          # Application images
    ├── js/              # JavaScript & face recognition
    ├── jsp/             # JSP pages
    ├── models/          # Face recognition models
    └── WEB-INF/         # Web configuration & libraries
```

## Application Flow

```text
User Registration
       ↓
     Login
       ↓
 KYC Submission
       ↓
Identity / Face Verification
       ↓
 Verification Result
       ↓
  Notifications
```

## Security

TruVerify includes multiple security mechanisms for handling sensitive KYC information:

* AES-based data encryption
* BCrypt password hashing
* Sensitive-data masking
* External configuration for credentials and API keys
* Separation of configuration values from the example configuration file

> **Security Note:** Do not commit real database credentials, API keys, Twilio credentials, or other secrets to the repository. Use `config.properties` locally and keep it excluded from Git.

## Project Highlights

* Implements an **Apache Struts 2 MVC-based web application**
* Integrates **Java backend services with JSP frontend**
* Uses **MySQL for persistent data storage**
* Demonstrates **face recognition for identity verification**
* Implements **encryption and password hashing**
* Supports **multi-channel customer notifications**
* Includes **Quartz-based scheduling**
* Generates PDF documents for application processes

## Future Enhancements

* Integration with production-grade KYC/document verification APIs
* Improved face verification and liveness detection
* Role-based access control for administrators and verification officers
* REST API integration for external applications
* Enhanced audit logging and monitoring
* Containerized deployment using Docker

## Author

**Sanjana Redekar**
