@remove 
Feature:Verify remove from cart functionality


Scenario:To verify user can remove products from cart
Given user added some products in the cart
When user removes items from cart
Then shopping cart is empty
