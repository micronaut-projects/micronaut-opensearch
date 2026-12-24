import { Property } from "java:io.micronaut.context.annotation";
import { HttpClient } from "java:io.micronaut.http.client";
import { Client } from "java:io.micronaut.http.client.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";

// The address of the OpenSearch container is supplied by micronaut.example.support.OpenSearchTestConfigurer for the
// "opensearch" environment
@Property({ name: "endpoints.health.details-visible", value: "anonymous" })
@Property({ name: "micronaut.http.client.read-timeout", value: "2M" })
@MicronautTest({ environments: ["opensearch"] })
export class HealthTest {

    @Inject
    @Client("/")
    private client!: HttpClient;

    @Test
    async healthTest(): Promise<void> {
        const json = (await this.client.retrieve("/health"))!;
        Assertions.assertTrue(json.includes("opensearch"));
    }
}
