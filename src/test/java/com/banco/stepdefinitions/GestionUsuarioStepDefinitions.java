package com.banco.stepdefinitions;

import org.assertj.core.api.Assertions;
import com.banco.models.Usuario;
import com.banco.questions.CodigoRespuesta;
import com.banco.tasks.ActualizarUsuarioApi;
import com.banco.tasks.ConsultarUsuarioApi;
import com.banco.tasks.CrearUsuarioApi;
import com.banco.tasks.EliminarUsuarioApi;
import com.banco.tasks.LoginUsuarioApi;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class GestionUsuarioStepDefinitions {

    // Se prepara el actor DESPUÉS de que el hook ConfigurarApi haga setTheStage()
    @Before
    public void prepararActor() {
        OnStage.theActorCalled("Ana");
    }

    private Actor ana() {
        return OnStage.theActorInTheSpotlight();
    }

    @Dado("que la API de Petstore está configurada")
    public void apiConfigurada() {
        Assertions.assertThat(ana()).isNotNull();
    }

    @Cuando("creo un usuario con numero de identificación {string}, nombre {string} y correo {string}")
    public void creoUsuario(String numeroId, String nombre, String correo) {
        ana().attemptsTo(CrearUsuarioApi.conDatos(new Usuario(numeroId, nombre, correo)));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Y("consulto el usuario por su numero de identificación {string}")
    public void consultoUsuario(String numeroId) {
        ana().attemptsTo(ConsultarUsuarioApi.conUsuario(numeroId));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Y("actualizo el usuario {string} a numero de identificación {string}, nombre {string} y correo {string}")
    public void actualizoUsuario(String actual, String nuevoId, String nuevoNombre,
            String nuevoCorreo) {
        ana().attemptsTo(ActualizarUsuarioApi.conDatos(actual,
                new Usuario(nuevoId, nuevoNombre, nuevoCorreo)));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Y("inicio sesión con el usuario {string}")
    public void loginUsuario(String username) {
        ana().attemptsTo(LoginUsuarioApi.conCredenciales(username, "1234"));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Y("elimino el usuario {string}")
    public void eliminoUsuario(String username) {
        ana().attemptsTo(EliminarUsuarioApi.conId(username));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Entonces("el código de respuesta debe ser {int}")
    public void codigoDebeSer(int esperado) {
        Assertions.assertThat(CodigoRespuesta.obtenido().answeredBy(ana())).isEqualTo(esperado);
    }
}
