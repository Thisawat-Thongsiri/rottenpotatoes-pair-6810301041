Feature: Filter movies by rating
  As a concerned parent
  So that I can quickly browse movies appropriate for my family
  I want to see only movies with a chosen rating

  Background:
    Given a movie "Men In Black" rated "PG-13" released in 1997 is in the catalog
    And a movie "Alien" rated "R" released in 1979 is in the catalog

  Scenario: Happy path - only the chosen rating is shown
    When I filter movies by rating "PG-13"
    Then I should see "Men In Black"
    And I should not see "Alien"

  Scenario: Sad path - no movie has the chosen rating
    When I filter movies by rating "G"
    Then I should see no movies

  Scenario: Newest movies come first in the full list
    When I list movies newest first
    Then I should see "Men In Black" before "Alien"

  Scenario: Movies can be sorted alphabetically by title
    When I list movies alphabetically
    Then I should see "Alien" before "Men In Black"