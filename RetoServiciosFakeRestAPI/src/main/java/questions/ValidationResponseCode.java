package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;

public class ValidationResponseCode implements Question <Boolean> {

    private final int statusCode;

    public ValidationResponseCode(int statusCode) {
        this.statusCode = statusCode;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return LastResponse.received().answeredBy(actor).getStatusCode()==statusCode;
    }
    public static ValidationResponseCode is(int statusCode){
        return new ValidationResponseCode(statusCode);
    }
}
