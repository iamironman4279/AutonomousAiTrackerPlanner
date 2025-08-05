#!/bin/bash
cd backend
mvn test
cd ../nlp-parser
python -m unittest discover tests
