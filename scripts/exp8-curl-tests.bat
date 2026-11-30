@echo off
REM Experiment 8: CRUD testing with cURL (Windows CMD)
REM Start the application first. Replace 11 with the ID returned by the POST request.
set BASE=http://localhost:8081
set ID=11

echo === 1. GET all students
curl -i %BASE%/students
echo.
echo === 2. GET student 1
curl -i %BASE%/students/1
echo.
echo === 3. POST new student (ID is generated)
curl -i -X POST %BASE%/students -H "Content-Type: application/json" -d "{\"name\":\"Karan Verma\",\"email\":\"karan@example.com\"}"
echo.
echo === 4. GET new student
curl -i %BASE%/students/%ID%
echo.
echo === 5. PUT update
curl -i -X PUT %BASE%/students/%ID% -H "Content-Type: application/json" -d "{\"name\":\"Karan Sharma\",\"email\":\"karan.sharma@example.com\"}"
echo.
echo === 6. GET updated student
curl -i %BASE%/students/%ID%
echo.
echo === 7. DELETE student
curl -i -X DELETE %BASE%/students/%ID%
echo.
echo === 8. GET deleted student (expect 404)
curl -i %BASE%/students/%ID%
echo.
