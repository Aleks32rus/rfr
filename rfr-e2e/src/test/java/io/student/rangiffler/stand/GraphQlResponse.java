package io.student.rangiffler.stand;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.net.http.HttpResponse;
import java.util.function.Predicate;

/**
 * Определяет готовность GraphQL по результату запроса имени корневого типа.
 */
public final class GraphQlResponse implements Predicate<HttpResponse<String>> {
    private final JsonMapper mapper = new JsonMapper();

    @Override
    public boolean test(HttpResponse<String> response) {
        if (response.statusCode() != 200 || response.body().isBlank()) {
            return false;
        }
        try {
            JsonNode result = mapper.readTree(response.body());
            JsonNode type = result.path("data").path("__typename");
            return !result.has("errors") && type.isString() && !type.asString().isBlank();
        } catch (JacksonException failure) {
            return false;
        }
    }
}
