@smoke
Feature: User menu Drop down validation 
Scenario: User Menu drop down verification 
Given User is logged into the application
Then i should be able to see homepage
When User clicks on the user menu dropdown
Then User Menu should display the following options
      | My Profile                     |
      | My Settings                    |
      | Developer Console              |
      | Switch to Lightning Experience |
      | Logout                         |
