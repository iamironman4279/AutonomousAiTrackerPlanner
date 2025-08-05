#!/bin/bash
cd backend
mvn clean package
docker build -t productivity-backend .
cd ../nlp-parser
docker build -t nlp-parser .
cd ..
docker-compose up -d
