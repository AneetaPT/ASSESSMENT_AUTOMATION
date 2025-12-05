@logout
Feature:Verify logout functionality


Scenario: verify user can logout
Given user is in the homepage page to perform logout
When user click on logout
Then user logged out successfully
