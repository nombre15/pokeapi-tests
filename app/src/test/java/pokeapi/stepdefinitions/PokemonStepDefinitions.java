package pokeapi.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import pokeapi.tasks.GetPokemon;

import static net.serenitybdd.screenplay.rest.questions.ResponseConsequence.seeThatResponse;

public class PokemonStepDefinitions {

    private Actor ash = Actor.named("Ash");

    @When("I request the Pokemon {string}")
    public void i_request_the_pokemon(String pokemonName) {
        ash.can(CallAnApi.at("https://pokeapi.co/api/v2"));

        ash.attemptsTo(
                GetPokemon.called(pokemonName)
        );
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int statusCode) {
        ash.should(
                seeThatResponse(response ->
                        response.statusCode(statusCode)
                )
        );
    }
}
