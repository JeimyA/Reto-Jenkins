package questions;

import io.restassured.path.json.JsonPath;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;

public class ExtractInformation implements Question<String> {
    private final String jsonPath;

    public ExtractInformation(String jsonPath) {
        this.jsonPath = jsonPath;
    }

    @Override
    public String answeredBy(Actor actor) {
        JsonPath json= LastResponse.received().answeredBy(actor).jsonPath();
        return json.getString(jsonPath);
    }
    public static ExtractInformation from(String jsonPath){
        return new ExtractInformation(jsonPath);
    }
}
