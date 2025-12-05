@login
Feature:Verify login functionality


Scenario Outline:To verify user can login using valid credentials
Given user is in the login page to check valid credentials
When user enter valid "<username>" "<password>"
Then user navigates to demowebshop home page
Examples:
	|	username|password|
	|	aneetatomy@gmail.com|pass@123|

Scenario Outline:To verify user cannot login using invalid credentials
Given user is in the login page to check invalid credentials
When user enter invalid "<username>" "<password>"
Then user stays in login page
Examples:
	|	username|password|
	|	aneetatomy@gmail.com|pass@124|
