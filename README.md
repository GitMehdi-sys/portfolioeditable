# Portfolio Editable

![CI](https://github.com/GitMehdi-sys/portfolioeditable/actions/workflows/ci.yml/badge.svg)

## Overview

**Portfolio Editable** is a personal portfolio website built with **Spring Boot**, **Thymeleaf**, and **Maven**.  
It allows showcasing projects, skills, and personal information in a professional and dynamic way.  

This project is structured for **CI/CD**, meaning code is automatically built and tested with **GitHub Actions** on every push to the `main` branch.

---

## Features

- Dynamic project and skills display
- Fully responsive design (works on desktop and mobile)
- Thymeleaf templates for clean HTML rendering
- Backend logic using Spring Boot
- CI pipeline with Maven to build and test automatically
- Ready for deployment to cloud platforms (Render, Railway, etc.)

---

## Project Structure

portfolioeditable/
├── .github/workflows/ci.yml # CI/CD pipeline
├── profolio/ # Spring Boot project
│ ├── src/main/java/ # Java source code
│ ├── src/main/resources/ # Templates, static files, configs
│ ├── src/test/java/ # Unit tests
│ └── pom.xml # Maven project file
├── README.md # Project overview


---

## Prerequisites

Make sure you have installed:

- Java JDK 17+
- Maven 3+
- Git

---

## How to Run Locally

1. Clone the repository:

```bash
git clone https://github.com/GitMehdi-sys/portfolioeditable.git
cd portfolioeditable/profolio
2. Build the project with Maven:

  mvn clean package


3. Run the Spring Boot application:

  mvn spring-boot:run


4. Open your browser and visit:

http://localhost:8080


CI/CD

Every push to the main branch triggers GitHub Actions workflow.

The workflow builds the project, runs tests, and reports success/failure.

Workflow file location: .github/workflows/ci.yml

Deployment

You can deploy this project to:

Render (free tier)

Railway

Heroku (legacy)

Docker container (optional)

Contributing

Fork the repository

Create a feature branch (git checkout -b feature-name)

Commit changes (git commit -m "Add feature")

Push to branch (git push origin feature-name)

Open a pull request

License

This project is licensed under the MIT License.

Contact

Elmehdi Elmouate

GitHub: GitMehdi-sys

Email: mehdielmo2020@gmail.com


---

This README includes:  
✅ Project overview  
✅ Features  
✅ Structure  
✅ Local setup  
✅ CI/CD info  
✅ Deployment guide  
✅ Contribution and contact  

---

If you want, I can **also add a “Live Demo” section** that will **automatically update once your CI/CD deploys the project** so anyone can click the link.  

Do you want me to add that?
