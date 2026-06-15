@smoke
Feature: Leads Functionality
 
  
  Scenario: Verify user can navigate to Leads tab
  Given User is logged into the application
    When User clicks on the Leads tab
    Then Leads page should be displayed successfully

  Scenario: Verify Lead View dropdown options are displayed
  Given User is logged into the application
    When User clicks on the Leads tab
    And User opens the Lead View dropdown
    Then All available Lead View options should be displayed

  Scenario: Verify Today's Leads view
  Given User is logged into the application
    When User clicks on the Leads tab
    And User selects "Today's Leads" from the Lead View dropdown
    And User clicks the Go button
    Then Today's Leads should be displayed