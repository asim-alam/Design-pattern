@echo off
javac -d . *.java
if %errorlevel% equ 0 (
    java com.example.solid.App
)
