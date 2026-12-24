package micronaut.example.aws

import io.micronaut.context.annotation.Property
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.{assertInstanceOf, assertTrue}
import org.junit.jupiter.api.Test
import org.opensearch.client.transport.OpenSearchTransport
import org.opensearch.client.transport.aws.AwsSdk2Transport

@Property(name = "micronaut.opensearch.aws.enabled", value = "true")
@Property(
  name = "micronaut.opensearch.aws.endpoint",
  value = "search-micronautguide-2abc3a4ab4s2cabc2r2vmbja.aos.us-east-1.on.aws"
)
@Property(name = "micronaut.opensearch.aws.signing-region", value = "us-east-1")
@Property(name = "micronaut.opensearch.rest-client.enabled", value = "false")
@MicronautTest(startApplication = false)
class AwsSdk2TransportOptionsBeanCreatedEventListenerTest @Inject() (
  transport: OpenSearchTransport,
  listener: AwsSdk2TransportOptionsBeanCreatedEventListener
):

  @Test
  def listenerCustomizesTheTransportOptions(): Unit =
    assertInstanceOf(classOf[AwsSdk2Transport], transport)
    assertTrue(listener.invoked)
