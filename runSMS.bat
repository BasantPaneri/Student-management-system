@REM javac Student.java
@REM javac User.java
@REM javac LOG.java
@REM javac Utility.java
@REM javac Authentication.java
@REM javac StudentRegister.java
@REM javac Main.java
@REM javac SMS/studentManagementSystem/*.java
@REM @REM javac *.java
@REM java SMS.studentManagementSystem.Main

@echo off

javac SMS/studentManagementSystem/*.java

if %errorlevel% neq 0 (
    echo Compilation failed
    pause
    exit /b
)

java SMS.studentManagementSystem.Main

pause