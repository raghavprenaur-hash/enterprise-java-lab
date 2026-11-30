@echo off
REM Experiment 9: Spring Security HTTP Basic tests (Windows CMD)
set BASE=http://localhost:8081

echo === Test 1: public endpoint (expect 200)
curl -i %BASE%/hello
echo.
echo === Test 2: protected endpoint, no credentials (expect 401)
curl -i %BASE%/students
echo.
echo === Test 3: protected endpoint, correct credentials (expect 200)
curl -i -u admin:admin123 %BASE%/students
echo.
echo === Test 4: protected endpoint, wrong password (expect 401)
curl -i -u admin:wrong123 %BASE%/students
echo.
