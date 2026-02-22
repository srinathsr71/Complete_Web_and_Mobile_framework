@echo off
setlocal enabledelayedexpansion

echo -------------------------------------
echo         Test Execution Runner
echo -------------------------------------
echo Select Platform:
echo   1. Web
echo   2. Mobile
set /p platformChoice=Enter your choice (1 or 2):

if "%platformChoice%"=="1" goto WEB
if "%platformChoice%"=="2" goto MOBILE

echo Invalid choice. Please run again.
goto END


:WEB
echo.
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
set /p tags=Enter Cucumber tags (e.g. @login):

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
  echo Running Web Tests Locally...
  call mvn clean test -Dplatform=web -Denv=%env% -Dbrowser=%browser% -Dheadless=%headless% -Dcucumber.filter.tags="%tags%"
  goto END
)

if "%execMode%"=="2" (
  echo Running Web Tests on Selenium Grid...

  rem ====== PRESET GRID URL HERE ======
  set gridUrl=http://127.0.0.1:4444/wd/hub

  call mvn clean test -Dplatform=web -Denv=%env% -Dbrowser=%browser% -Dheadless=%headless% -DgridUrl=%gridUrl% -Dcucumber.filter.tags="%tags%"
  goto END
)

echo Invalid execution mode.
goto END



:MOBILE
echo.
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
set /p tags=Enter Cucumber tags (e.g. @mobile):

echo.
echo Select Mobile Execution:
echo   1. Local Appium
echo   2. Remote Cloud (BrowserStack / Grid)
set /p mobileExec=Enter your choice (1 or 2):

if "%mobileExec%"=="1" (
   echo Running Mobile Tests Locally...

   rem Local Appium server URL
   set appiumUrl=http://127.0.0.1:4723/wd/hub

   call mvn clean test -Dplatform=mobile -Denv=%env% -DappiumServerUrl=%appiumUrl% -Dcucumber.filter.tags="%tags%"
   goto END
)

if "%mobileExec%"=="2" (
   echo Running Mobile Tests on Remote Cloud...

   rem ====== PRESET CLOUD GRID URL ======
   set gridUrl=https://hub.browserstack.com/wd/hub

   call mvn clean test -Dplatform=mobile -Denv=%env% -DgridUrl=%gridUrl% -Dcucumber.filter.tags="%tags%"
   goto END
)

echo Invalid mobile execution option.
goto END


:END
echo.
echo Execution Completed.
pause
endlocal
