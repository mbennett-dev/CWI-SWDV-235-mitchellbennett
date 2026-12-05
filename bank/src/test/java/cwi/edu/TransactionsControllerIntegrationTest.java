package cwi.edu;

import static io.javalin.apibuilder.ApiBuilder.crud;
import static io.javalin.apibuilder.ApiBuilder.path;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.http.HttpRequest.BodyPublishers;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import io.javalin.Javalin;
import io.javalin.testtools.JavalinTest;

@TestMethodOrder(OrderAnnotation.class)
class TransactionsControllerIntegrationTest {

    private final Javalin app = Javalin.create(config -> {
        config.routes.apiBuilder(() -> {
            path("/transactions", () -> {
                crud("/{id}", new TransactionsController());
            });
        });
    });

    @Test
    @Order(1)
    void get_transaction_returns_200_after_create() {
        JavalinTest.test(app, (server, client) -> {
            var createResponse = client.request("/transactions", request ->
                request.post(BodyPublishers.ofString("Deposit")));

            assertEquals(302, createResponse.code());

            var getResponse = client.get("/transactions/1");

            assertEquals(200, getResponse.code());
            assertTrue(getResponse.body().string().contains("Deposit"));
        });
    }
}
