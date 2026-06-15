Feature:implementing login functionality 

@smoke
Scenario:Successful login

Given the url "https://login.salesforce.com/"
When i land in "LoginPage"
When i enter the username as "josnacp85.a4c8d514e143@agentforce.com"
When i enter the password as "Learn#2026"
When i click the login button
Then i should be able to see homepage

 @regression
Scenario:UnSuccessful login


When i entered the username as "josnacp85.a4c8d514e143@agentforce.com"
When i land in "LoginPage"
When i entered the password as " "
When i clicked the login button
Then i should be able to see error message as "Error: Please enter your password."