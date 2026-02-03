Feature: PokeAPI Pokemon endpoint

  Scenario: Get a Pokemon by name
    When I request the Pokemon "mareep"
    Then the response status code should be 200
