package pokeapi.abilities;

import net.serenitybdd.screenplay.Ability;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

public class CallThePokeApi {

    private static final String BASE_URL = "https://pokeapi.co/api/v2";

    public static Ability atBaseUrl() {
        return CallAnApi.at(BASE_URL);
    }
}
