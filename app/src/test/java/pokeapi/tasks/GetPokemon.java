package pokeapi.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetPokemon implements Task {

    private final String pokemonName;

    public GetPokemon(String pokemonName) {
        this.pokemonName = pokemonName;
    }

    public static GetPokemon called(String pokemonName) {
        return instrumented(GetPokemon.class, pokemonName);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/pokemon/{name}")
                        .with(request ->
                                request.pathParam("name", pokemonName)
                        )
        );
    }
}
