@tag
Feature: Error validation
  I want to use this template for my feature file

  @tag2
  Scenario Outline: Title of your scenario outline
    Given I landed on Ecommerce Page
    When Logged in with username <name> and Password <password>
    Then "Incorrect email or password." message is displayed

    Examples: 
      | name             | password
      | bestQA@gmail.com | Iamthebest
