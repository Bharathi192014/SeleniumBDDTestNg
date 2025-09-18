Feature: AT&T Offer Details

 @offerDetails
  Scenario: Validate offer popup header after login
    Given I login to myAT&T
    When I click on See Offer Details
    Then the offer popup should display header "iPhone 17 Series and iPhone Air Trade-in Offer"
    And user click on AdditionalInfoTerms and verify header "AT&T Consumer Service Agreement" in new window
