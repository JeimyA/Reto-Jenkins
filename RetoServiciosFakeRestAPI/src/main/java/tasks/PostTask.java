package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostTask implements Task {

    private final String endpoint;
    private final Map<String, Object> body;

    public PostTask(String endpoint, Map<String, Object> body) {
        this.endpoint = endpoint;
        this.body = body;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to(endpoint)
                        .with(request -> request.body(body).contentType("application/json"))
        );

      }
    public static PostTask to(String endpoint, Map<String, Object> body){
        return instrumented(PostTask.class, endpoint, body);
    }
}
