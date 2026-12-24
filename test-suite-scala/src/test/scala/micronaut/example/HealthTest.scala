package micronaut.example

import io.micronaut.context.annotation.Property
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.opensearch.testresources.OpenSearch
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.{Test, TestInstance}

import java.util

@MicronautTest
@Property(name = "endpoints.health.details-visible", value = "anonymous")
@Property(name = "micronaut.http.client.read-timeout", value = "2M")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class HealthTest extends TestPropertyProvider:

  override def getProperties: util.Map[String, String] = OpenSearch.getProperties

  @Test
  def healthTest(@Client("/") httpClient: HttpClient): Unit =
    val json = httpClient.toBlocking.retrieve("/health")
    assertTrue(json.contains("opensearch"))
