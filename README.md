# AI Job Filter 
This Application takes user provided jobs and resumes, parses the skills from each
and provides the user with a list of matching skills, missing skills, and a match
score. 

## Demo

## Features
- Parses Skills from a resume and a job listing
- Shows matching skills, missing skills and a match score
- Stores full jobs and resumes in user accessible repository

## Tech Stack 
Java, Maven, Spring Boot, JavaScript, React (Vite), PostgreSQL, Ollama, Docker,
Postgre Admin, CSS, HTMl

## Getting Started

### Prerequisites 
What you'll need to install before running this application: 
- Java
- Docker
- Node.js
- Git

## Getting Started 

### 1. Clone the repository
bash: 
git clone https://github.com/Robert-Fraser/aiJobfilter.git
cd aiJobfilter

### 2. Start PostgreSQL
bash: 
docker composer up -d

### 3. Start Ollama and download the model
bash: 
docker run -d --name ollama -p 11434:11434 -v ollama:/root/.ollama ollama/ollama
docker exec ollama ollama pull qwen2.5:3b

On later runs use "docker start ollama".

### 4. Start the backend 
bash:
./mvnw spring-boot

The API runs on port 8080.

### 5. Start the frontend
In a second terminal: 
bash:
cd frontend
npm install
npm run dev

Open http://localhost:5173

## How It Works
1. You paste a job listing or resume into the react frontend.
2. The frontend sends the text the to Spring Boot REST API.
3. The backend prompts our local model qwen2.5:3b through Ollama to list the technical skills.
4. The raw text and extracted skills are saved in PostgreSQL.
5. When you select a job and resume, the backend compares their skill names, ignoring capitalization.
6. The application then presents the user with the matched skills, missing skills and a match score: the percentage of the jobs's skills found in the resume.

The model only extracts skills. Matching and scoring are done in Java. 

## What's next?
Implement job status tracking, accessible through the repository tab.
