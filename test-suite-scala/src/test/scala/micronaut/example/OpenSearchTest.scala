package micronaut.example

import io.micronaut.opensearch.testresources.OpenSearch
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import micronaut.example.service.{Movie, MovieService}
import org.awaitility.Awaitility.await
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{Test, TestInstance}

import java.util
import java.util.concurrent.TimeUnit.SECONDS

@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class OpenSearchTest extends TestPropertyProvider:

  override def getProperties: util.Map[String, String] = OpenSearch.getProperties

  @Test
  def testOpenSearch(movieService: MovieService): Unit =
    val movie = Movie("KJFDOD", "Die Hard")
    movieService.saveMovie(movie)
    await().atMost(10, SECONDS).until(() => movieService.searchMovies(movie.title).isDefined)
    assertEquals(Some(movie), movieService.searchMovies(movie.title))
