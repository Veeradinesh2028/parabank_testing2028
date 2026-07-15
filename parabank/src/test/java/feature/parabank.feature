
Feature: ParaBank Fund Transfer

Scenario: Register a new user
Given User launches the ParaBank application
When User clicks on Register
And User enters all the required registration details
And User clicks the Register button
Then User account should be created successfully
 
Scenario: Login with registered credentials
Given User is on the Login page
When User enters the registered username and password
And User clicks the Login button
Then User should be logged in successfully
 
Scenario: Transfer funds between accounts
Given User is logged into the application
When User clicks on Transfer Funds
And User selects the From Account
And User selects the To Account
And User enters the transfer amount
And User clicks the Transfer button
Then Fund transfer should be completed successfully