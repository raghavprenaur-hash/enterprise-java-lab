@echo off
REM Experiment 8: CRUD testing with cURL (Windows CMD)
REM Start the application first. Replace 11 with the ID returned by the POST request.
set BASE=http://localhost:8081
set ID=11
REM After Experiment 9 every request needs credentials
set AUTH=admin:admin123

echo === 1. GET all students
curl -i -u %AUTH% %BASE%/students
echo.
echo === 2. GET student 1
curl -i -u %AUTH% %BASE%/students/1
echo.
echo === 3. POST new student (ID is generated)
curl -i -u %AUTH% -X POST %BASE%/students -H "Content-Type: application/json" -d "{\"name\":\"Karan Verma\",\"email\":\"karan@example.com\"}"
echo.
echo === 4. GET new student
curl -i -u %AUTH% %BASE%/students/%ID%
echo.
echo === 5. PUT update
curl -i -u %AUTH% -X PUT %BASE%/students/%ID% -H "Content-Type: application/json" -d "{\"name\":\"Karan Sharma\",\"email\":\"karan.sharma@example.com\"}"
echo.
echo === 6. GET updated student
curl -i -u %AUTH% %BASE%/students/%ID%
echo.
echo === 7. DELETE student
curl -i -u %AUTH% -X DELETE %BASE%/students/%ID%
echo.
echo === 8. GET deleted student (expect 404)
curl -i -u %AUTH% %BASE%/students/%ID%
echo.
