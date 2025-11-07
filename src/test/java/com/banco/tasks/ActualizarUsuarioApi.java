package com.banco.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import com.banco.models.Usuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class ActualizarUsuarioApi implements Task {
    private final String usernameActual; // <-- usar este para el path
    private final Usuario usuarioNuevo; // <-- datos nuevos para el body

    public ActualizarUsuarioApi(String usernameActual, Usuario usuarioNuevo) {
        this.usernameActual = Objects.requireNonNull(usernameActual, "usernameActual requerido");
        this.usuarioNuevo = Objects.requireNonNull(usuarioNuevo, "usuarioNuevo requerido");
    }

    public static ActualizarUsuarioApi conDatos(String usernameActual, Usuario usuarioNuevo) {
        return instrumented(ActualizarUsuarioApi.class, usernameActual, usuarioNuevo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, Object> body = new HashMap<>();
        body.put("username", Objects.requireNonNull(usuarioNuevo.getNumeroIdentificacion(),
                "nuevo username requerido"));
        body.put("firstName",
                Objects.requireNonNull(usuarioNuevo.getNombre(), "nuevo nombre requerido"));
        body.put("email",
                Objects.requireNonNull(usuarioNuevo.getCorreo(), "nuevo correo requerido"));
        body.put("password", "1234");

        actor.attemptsTo(Put.to("/user/{username}")
                .with(req -> req.pathParam("username", usernameActual) // path = ID ACTUAL
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json").body(body)));
    }
}
