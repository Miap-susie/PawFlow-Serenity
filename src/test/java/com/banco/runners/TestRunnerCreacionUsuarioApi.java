package com.banco.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features/gestion_usuario.feature",
        glue = "com.banco", plugin = {"pretty"})
public class TestRunnerCreacionUsuarioApi {
}
