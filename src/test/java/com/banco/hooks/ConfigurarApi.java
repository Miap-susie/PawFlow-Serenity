package com.banco.hooks;

import io.cucumber.java.Before; // <-- Cucumber, NO JUnit
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

public class ConfigurarApi {

    private static String normalizar(String raw) {
        if (raw == null || raw.trim().isEmpty())
            return "https://petstore.swagger.io/v2";
        String s = raw.trim().replace(" ", "");
        if (!s.startsWith("http://") && !s.startsWith("https://"))
            s = "https://" + s;
        return s;
    }

    @Before(order = 0) // se ejecuta antes de cualquier step
    public void setUp() {
        String base = System.getProperty("restapi.baseurl", "https://petstore.swagger.io/v2");
        String baseUrl = normalizar(base);

        SerenityRest.useRelaxedHTTPSValidation();
        SerenityRest.enableLoggingOfRequestAndResponseIfValidationFails();

        OnStage.setTheStage(new OnlineCast()); // <-- crea el Stage
        Actor ana = OnStage.theActorCalled("Ana"); // <-- crea el actor
        ana.whoCan(CallAnApi.at(baseUrl)); // <-- habilidad REST

        System.out.println("[Serenity] Base URL: " + baseUrl); // log útil
    }
}
