:: Quick GitHub publish (Windows)
:: 1) Edit the 3 lines below, save, then double-click this file.

set GIT_USERNAME=YOUR_GITHUB_USERNAME
set REPO_NAME=assign2-solution
set REPO_URL=https://github.com/%GIT_USERNAME%/%REPO_NAME%.git

:: Optional: set your identity (one-time)
git config --global user.name "Seyed Tahmoores Khoshnoud Moghadam"
git config --global user.email "you@example.com"

:: Initialize repo
git init -b main 2>nul || (git init && git checkout -b main)

:: Add standard files if missing
if not exist README.md (
  echo Creating README.md...
  echo.>README.md
)
if not exist LICENSE (
  echo Creating LICENSE...
  echo MIT License>LICENSE
)
if not exist .gitignore (
  echo Creating .gitignore...
  echo target/>.gitignore
)

git add .
git commit -m "Initial commit"

:: Add remote & push
git remote add origin %REPO_URL%
git push -u origin main

echo Done!
pause
