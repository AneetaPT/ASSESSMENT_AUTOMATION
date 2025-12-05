@register
Feature:Verify register functionality


Scenario Outline:To verify user can register using valid credentials
Given user is in the registration page to check valid credentials
When user enter valid "<fname>" "<lname>" "<email>" "<password>" "<cpassword>"
Then user navigates to home page
Examples:
	|	fname|lname|email|password|cpassword	|
	|	aneeta|p t|aneetatomy@gmail.com|pass@123|pass@123|

Scenario Outline:To verify user cannot register using invalid credentials
Given user is in the registration page to check invalid credentials
When user enter invalid "<fname>" "<lname>" "<email>" "<password>" "<cpassword>"
Then user stays in registration page
Examples:
	|	fname|lname|email|password|cpassword	|
	|	aneeta|p t|aneeta@gmail.com|pass@|pass@|
