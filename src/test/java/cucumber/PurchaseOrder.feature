@tag
Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file

	Background:
	Given I landed on Ecommerce Page 
	
  @Regression
  Scenario Outline: Positive test of Submitting the order
    Given Logged in with username <name> and Password <password>
    When I add product <productName> from Cart
    And Checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." is displayed on confirmationpage

	Examples:
  | name              | password      | productName  |
  | bestQA@gmail.com  | Iamthebest10  | ZARA COAT 3  |

      
