package com.banco.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import com.banco.models.Usuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

public class CrearUsuarioApi implements Task {
    private final Usuario usuario;

    public CrearUsuarioApi(Usuario usuario) {
        this.usuario = Objects.requireNonNull(usuario, "usuario no puede ser nulo");
    }

    public static CrearUsuarioApi conDatos(Usuario usuario) {
        return instrumented(CrearUsuarioApi.class, usuario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, Object> body = new HashMap<>();
        body.put("username", Objects.requireNonNull(usuario.getNumeroIdentificacion(),
                "numeroIdentificacion requerido"));
        body.put("firstName", Objects.requireNonNull(usuario.getNombre(), "nombre requerido"));
        body.put("email", Objects.requireNonNull(usuario.getCorreo(), "correo requerido"));
        body.put("password", "1234");

        actor.attemptsTo(Post.to("/user").with(req -> req.header("Content-Type", "application/json")
                .header("Accept", "application/json").body(body)));
    }
}
