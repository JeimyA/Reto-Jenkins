package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import questions.ValidationResponseCode;
import tasks.GetTask;
import tasks.PostTask;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CrudAuthorsStepDefinition {

    private static final String API_URL = "https://fakerestapi.azurewebsites.net";
    private final Actor user = Actor.named("Tester");

    @Before
    public void setUp() {
        user.can(CallAnApi.at(API_URL));
    }

    @Given("que el usuario esta registrado en el sistema")
    public void usuarioEnElSistema() {
        OnStage.setTheStage(new OnlineCast());
        user.remember("Base url", "https://fakerestapi.azurewebsites.net");

    }
    @When("el usuario crea un nuevo autor en {string} con los  siguientes datos:")
    public void creaUnNuevoAutor(String endpoint, DataTable table) {
        List<Map<String, String>> listMap = table.asMaps(String.class, String.class);
        Map<String, Object> requestBody = new HashMap<>(listMap.get(0));
        System.out.println("Datos enviados: "+requestBody);
        user.attemptsTo(PostTask.to(endpoint, requestBody));

    }
    @Then("el usuario verifica que el  autor fue creado correctamente con un codigo de estado {int}")
    public void verificaAutorCreado(Integer statusCode) {
        assertThat(user.asksFor(ValidationResponseCode.is(statusCode))).isTrue();
        System.out.println("El codigo de estado es:" +statusCode);

    }
    @When("el usuario realiza una consulta de un autor a {string}")
    public void consultaAutorA(String endPoint) {
        user.attemptsTo(GetTask.to(endPoint));
    }

}
