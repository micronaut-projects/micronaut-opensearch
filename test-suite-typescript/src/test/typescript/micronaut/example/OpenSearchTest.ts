import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { Movie } from "./service/Movie";
import { MovieService } from "./service/MovieService";

// The address of the OpenSearch container is supplied by micronaut.example.support.OpenSearchTestConfigurer for the
// "opensearch" environment
@MicronautTest({ environments: ["opensearch"] })
export class OpenSearchTest {

    @Inject
    private movieService!: MovieService;

    @Test
    async testOpenSearch(): Promise<void> {
        const imdb = "KJFDOD";
        const title = "Die Hard";
        await this.movieService.saveMovie(new Movie(imdb, title));

        let result = await this.movieService.searchMovies(title);
        for (let tries = 0; tries < 20 && result === null; tries++) {
            await new Promise(resolve => setTimeout(resolve, 500));
            result = await this.movieService.searchMovies(title);
        }

        Assertions.assertNotNull(result);
        Assertions.assertEquals(title, result!.title);
        Assertions.assertEquals(imdb, result!.imdb);
    }
}
