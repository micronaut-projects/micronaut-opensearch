import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenSearchTransport } from "java:org.opensearch.client.transport";
import { AwsSdk2Transport } from "java:org.opensearch.client.transport.aws";
import { AwsSdk2TransportOptionsBeanCreatedEventListener } from "./AwsSdk2TransportOptionsBeanCreatedEventListener";

@Property({ name: "micronaut.opensearch.aws.enabled", value: "true" })
@Property({ name: "micronaut.opensearch.aws.endpoint", value: "search-micronautguide-2abc3a4ab4s2cabc2r2vmbja.aos.us-east-1.on.aws" })
@Property({ name: "micronaut.opensearch.aws.signing-region", value: "us-east-1" })
@Property({ name: "micronaut.opensearch.rest-client.enabled", value: "false" })
@MicronautTest({ startApplication: false })
export class AwsSdk2TransportOptionsBeanCreatedEventListenerTest {

    @Inject
    private transport!: OpenSearchTransport;

    @Inject
    private listener!: AwsSdk2TransportOptionsBeanCreatedEventListener;

    @Test
    listenerCustomizesTheTransportOptions(): void {
        Assertions.assertTrue(this.transport instanceof AwsSdk2Transport);
        Assertions.assertTrue(this.listener.isInvoked());
    }
}
