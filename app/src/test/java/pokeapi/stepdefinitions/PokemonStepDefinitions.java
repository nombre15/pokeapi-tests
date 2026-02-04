package pokeapi.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import pokeapi.tasks.GetPokemon;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.not;
import static net.serenitybdd.screenplay.rest.questions.ResponseConsequence.seeThatResponse;

public class PokemonStepDefinitions {

    private Actor hoso = Actor.named("hoso");

    @When("Busco el Pokemon {string}")
    public void busco_el_pokemon(String pokemonName) {
        hoso.can(CallAnApi.at("https://pokeapi.co/api/v2"));

        hoso.attemptsTo(
                GetPokemon.called(pokemonName)
        );
    }

    @Then("el codigo de respuesta deberia ser {int}")
    public void el_codigo_de_respuesta_deberia_ser(int statusCode) {
        hoso.should(
                seeThatResponse(response ->
                        response.statusCode(statusCode)
                )
        );
    }

    @Then("el nombre del pokemon deberia ser {string}")
    public void el_nombre_del_pokemon_deberia_ser(String name) {
        hoso.should(
            seeThatResponse(response ->
                response.body("name", equalTo(name))
            )
        );
    }

    @Then("la id del pokemon deberia ser mayor a cero")
    public void la_id_del_pokemon_deberia_ser_mayor_a_cero() {
        hoso.should(
            seeThatResponse(response ->
                response.body("id", greaterThan(0))
            )
        );
    }

    @Then("el pokemon deberia ser de tipo electrico")
    public void el_pokemon_deberia_ser_de_tipo_electrico() {
        hoso.should(
            seeThatResponse(response ->
                response.body("types.type.name", hasItem("electric"))
            )
        );
    }

    @Then("el body de la respuesta no deberia estar vacio")
    public void el_body_de_la_respuesta_no_deberia_estar_vacio() {
        hoso.should(
            seeThatResponse(response ->
                response.body(not(is(emptyOrNullString())))
            )
        );
    }
}
