package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetTask implements Task {

    private final String endPoint;

    public GetTask(String endPoint) {
        this.endPoint = endPoint;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(Get.resource(endPoint));
    }
    public static GetTask to(String endPoint){
        return instrumented(GetTask.class, endPoint);
    }
}
