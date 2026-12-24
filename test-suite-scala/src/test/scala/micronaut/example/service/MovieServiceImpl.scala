package micronaut.example.service

import jakarta.inject.Singleton
import micronaut.example.configuration.AppConfiguration
import micronaut.example.exception.MovieServiceException
import org.opensearch.client.opensearch.OpenSearchClient
import org.opensearch.client.opensearch.core.IndexRequest
import org.slf4j.LoggerFactory

import scala.jdk.CollectionConverters.*
import scala.util.control.NonFatal

@Singleton
class MovieServiceImpl(appConfiguration: AppConfiguration, client: OpenSearchClient) extends MovieService:

  private val log = LoggerFactory.getLogger(classOf[MovieServiceImpl])

  override def saveMovie(movie: Movie): String =
    try
      val indexResponse = client.index(createIndexRequest(movie))
      val id = indexResponse.id
      log.info("Document for '{}' {} successfully in ES. The id is: {}", movie, indexResponse.result, id)
      id
    catch
      case NonFatal(e) =>
        val errorMessage = s"An exception occurred while indexing '$movie'"
        log.error(errorMessage)
        throw MovieServiceException(errorMessage, e)

  private def createIndexRequest(movie: Movie): IndexRequest[Movie] =
    IndexRequest.Builder[Movie]()
      .index(appConfiguration.moviesIndexName)
      .document(movie)
      .build()

  override def searchMovies(title: String): Option[Movie] =
    try
      val searchResponse = client.search(
        s =>
          s.index(appConfiguration.moviesIndexName)
            .query(q => q.`match`(m => m.field("title").query(fq => fq.stringValue(title)))),
        classOf[Movie]
      )
      log.info(
        "Searching for '{}' took {} and found {}",
        title,
        searchResponse.took,
        searchResponse.hits.total.value
      )
      searchResponse.hits.hits.asScala.headOption.flatMap(hit => Option(hit.source))
    catch
      case NonFatal(e) =>
        val errorMessage = s"An exception occurred while searching for title '$title'"
        log.error(errorMessage)
        throw MovieServiceException(errorMessage, e)
