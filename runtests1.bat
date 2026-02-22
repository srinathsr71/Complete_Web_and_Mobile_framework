@echo off
setlocal EnableDelayedExpansion
title Web + Mobile Automation Runner

:: ======================================================================
:: MAVEN SAFE EXECUTION (AV / TEMP ISSUES AVOIDED)
:: ======================================================================
set MAVEN_REPO=D:\maven-repo
set MAVEN_TEMP=D:\maven-temp
set BUILD_DIR=D:\maven-build

set MAVEN_OPTS=-Dmaven.repo.local=%MAVEN_REPO% -Djava.io.tmpdir=%MAVEN_TEMP% -Dproject.build.directory=%BUILD_DIR%
set TEMP=%MAVEN_TEMP%
set TMP=%MAVEN_TEMP%

if not exist "%MAVEN_REPO%" mkdir "%MAVEN_REPO%"
if not exist "%MAVEN_TEMP%" mkdir "%MAVEN_TEMP%"
if not exist "%BUILD_DIR%" mkdir "%BUILD_DIR%"

cls
echo ===============================================================
echo                 AUTOMATION EXECUTION PANEL
echo ===============================================================
echo.
echo  Select Execution Platform
echo  ----------------------------------
echo   1) Web (Selenium)
echo   2) Mobile (Appium)
echo ____________________________________
set /p platformChoice=Enter choice (1 or 2):

if "%platformChoice%"=="1" goto WEB
if "%platformChoice%"=="2" goto MOBILE

echo Invalid option.
pause
exit /b


:: ===============================================================
:: WEB EXECUTION
:: ===============================================================
:WEB
cls
echo ================= WEB AUTOMATION RUN =================
echo   Web Platform Selected
set platform=web

echo.
echo Select Environment:
echo   1. Dev
echo   2. Test
echo   3. Stage
echo   4. Prod
set /p envChoice=Enter your choice (1,2,3,4):

if "%envChoice%"=="1" set env=dev
if "%envChoice%"=="2" set env=test
if "%envChoice%"=="3" set env=stage
if "%envChoice%"=="4" set env=prod

echo.
set /p tags=Enter Cucumber Tags (EX: @login,@sanity):

echo.
echo Select Browser:
echo   1. Chrome
echo   2. Firefox
set /p browserChoice=Enter your choice (1 or 2):

if "%browserChoice%"=="1" (
   set browser=chrome
) else if "%browserChoice%"=="2" (
   set browser=firefox
) else (
   echo Invalid browser option.
   goto END
)

echo.
echo Select Browser Mode:
echo   1. Normal
echo   2. Headless
set /p modeChoice=Enter your choice (1 or 2):

if "%modeChoice%"=="1" (
   set headless=false
) else if "%modeChoice%"=="2" (
   set headless=true
) else (
   echo Invalid mode option.
   goto END
)

echo.
echo Select Execution Mode:
echo   1. Local
echo   2. Remote (Selenium Grid)
set /p execMode=Enter your choice (1 or 2):

if "%execMode%"=="1" (
    echo Running WEB execution locally...
    mvn clean test ^
     -Dplatform=web ^
     -Denv=%env% ^
     -Dbrowser=%browser% ^
     -Dheadless=%headless% ^
     -Dcucumber.filter.tags="%tags%"
    goto END
)

if "%execMode%"=="2" (
    set gridUrl=http://127.0.0.1:4444/wd/hub
    echo Running WEB execution on Grid...
    mvn clean test ^
     -Dplatform=web ^
     -Denv=%env% ^
     -Dbrowser=%browser% ^
     -Dheadless=%headless% ^
     -DgridUrl=%gridUrl% ^
     -Dcucumber.filter.tags="%tags%"
    goto END
)

goto END


:: ===============================================================
:: MOBILE EXECUTION
:: ===============================================================
:MOBILE
cls
echo =============== MOBILE AUTOMATION RUN =================
echo   Mobile Platform Selected
set platform=mobile

echo.
echo Select Environment:
echo   1. Dev
echo   2. Test
echo   3. Stage
echo   4. Prod
set /p envChoice2=Enter your choice (1,2,3,4):

if "%envChoice2%"=="1" set env=dev
if "%envChoice2%"=="2" set env=test
if "%envChoice2%"=="3" set env=stage
if "%envChoice2%"=="4" set env=prod


echo.
echo Select Mobile OS:
echo   1) Android
echo   2) iOS
set /p osChoice=Enter your choice (1 or 2):

if "%osChoice%"=="1" set mobileOS=android
if "%osChoice%"=="2" set mobileOS=ios

if "%mobileOS%"=="" (
    echo Invalid Mobile OS selection
    pause
    exit /b
)

echo.
set /p tags=Enter Mobile Tags (EX: @mobile,@smoke):

echo.
echo Select Mobile Execution:
echo   1. Local Appium
echo   2. Remote Cloud (BrowserStack / Grid)
set /p mobileExec=Enter your choice (1 or 2):

if "%mobileExec%"=="1" (
   echo.
   echo Running MOBILE on Local Appium...
   mvn clean test ^
    -Dplatform=mobile ^
    -DmobileOS=%mobileOS% ^
    -Denv=%env% ^
    -DstartAppium=true ^
    -Dcucumber.filter.tags="%tags%"
   goto END
)

if "%mobileExec%"=="2" (
   set gridUrl=https://hub.browserstack.com/wd/hub
   echo.
   echo Running MOBILE on Cloud/Grid...
   mvn clean test ^
    -Dplatform=mobile ^
    -DmobileOS=%mobileOS% ^
    -Denv=%env% ^
    -DgridUrl=%gridUrl% ^
    -Dcucumber.filter.tags="%tags%"
   goto END
)

goto END


:: ===============================================================
:: END
:: ===============================================================
:END
echo.
echo ==================================================
echo                 EXECUTION COMPLETED
echo ==================================================
pause
exit /b
