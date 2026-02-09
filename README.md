# Calley Teams Automation

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven

## Test Scenarios Automated
1. User Registration
2. User Login
3. Add Agent
4. CSV Upload

## Important Note
This project runs against production URLs protected by CAPTCHA/SSO.
Due to this:
- Login-dependent test cases may be skipped
- Skips are intentional and handled gracefully
- This follows real-world automation best practices

## How to Run
```bash
mvn clean test

