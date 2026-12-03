package com.sebpostigo.rental.security;

import static org.assertj.core.api.Assertions.assertThat;

import com.sebpostigo.rental.IntegrationTest;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

/** Needs a real Tomcat: the container, not MockMvc, decodes the percent-encoded path off the wire. */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
		properties = "app.jwt.secret=test-secret-that-is-at-least-32-characters")
class EncodedPathRateLimitTest extends IntegrationTest {

	private final HttpClient http = HttpClient.newHttpClient();

	@Value("${local.server.port}")
	private int port;

	private int loginAt(String rawPath) throws Exception {
		HttpRequest request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + rawPath))
			.header("Content-Type", "application/x-www-form-urlencoded")
			.POST(HttpRequest.BodyPublishers.ofString("username=ghost%40example.com&password=wrong"))
			.build();
		return http.send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
	}

	/** %6c is "l": Spring MVC routes /auth/%6cogin to the login handler, so the limiter must see it too. */
	@Test
	void percentEncodingThePathDoesNotEscapeTheRateLimit() throws Exception {
		for (int i = 0; i < 10; i++) {
			assertThat(loginAt("/auth/login")).isEqualTo(401);
		}

		assertThat(loginAt("/auth/%6cogin")).isEqualTo(429);
	}

}
