#!/usr/bin/env bash
# Run from inside "Java FSD Exercise". Create an EMPTY repo named Java-FSD-Exercise on GitHub first.
set -e
git init
git add .
git status
git commit -m "Initial commit - Spring Boot User Management, Employee Management and MongoDB notes"
git branch -M main
git remote add origin https://github.com/srreevaishnavi3112/Java-FSD-Exercise.git
git remote -v
git push -u origin main
