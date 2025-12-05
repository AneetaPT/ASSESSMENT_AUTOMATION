@addtocart
Feature:Verify addtocart functionality


Scenario:To verify user can add products to cart
Given user is in the home page to check add to cart of in stock items
When user select a product and press add to cart
Then product visible in shopping cart
