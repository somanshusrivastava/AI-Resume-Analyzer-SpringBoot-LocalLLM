![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![Ollama](https://img.shields.io/badge/Ollama-Local%20LLM-purple)
![Apache PDFBox](https://img.shields.io/badge/Apache%20PDFBox-PDF%20Parser-red)
![REST API](https://img.shields.io/badge/REST-API-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange)

# AI Resume Analyzer using Spring Boot & Local LLM

## Overview

AI Resume Analyzer is a web application that evaluates resumes automatically using Artificial Intelligence. It analyzes uploaded resumes and generates a resume score, strengths, skill gaps, improvement suggestions, and interview questions.

The project uses a Local Large Language Model through Ollama to ensure privacy and remove dependency on external APIs.

## Features

• Upload Resume (PDF)  
• AI Resume Evaluation  
• Resume Score Generation  
• Strength and Skill Gap Analysis  
• Technical Interview Question Generation  
• Resume Analysis History  
• Local AI Processing (No API dependency)

## Technology Stack

Backend:
Java  
Spring Boot  
Spring MVC  
Spring Data JPA  

Frontend:
Thymeleaf  
HTML  
CSS  

Database:
MySQL  

AI Integration:
Ollama Local LLM

## System Flow

User Upload Resume → PDF Text Extraction → AI Analysis → Score Extraction → Store Result → Display Result

## Project Structure

controller → Handles HTTP requests  
service → Business logic and AI integration  
repository → Database operations  
model → Database entity classes  
util → Utility classes like PDF extractor  
templates → Frontend HTML pages

## Future Enhancements

• ATS keyword detection  
• Skill scoring system  
• Cloud deployment  
• Faster AI models  
• Resume formatting suggestions

## Author

Somanshu Srivastava
