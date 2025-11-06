Feature: Srasys academy login page testing 

Scenario Outline: long page testing with valid credentials 
Given user should launch srasys appplication
When user should enter valid '<username>' and valid '<password>'
And user should click on login button
Then user should land on courses page
Examples:
|username|password|

