import { Singleton } from "java:jakarta.inject";
import { OpenSearchAsyncClient } from "java:org.opensearch.client.opensearch";
import { MatchQuery } from "java:org.opensearch.client.opensearch._types.query_dsl";
import { IndexRequest } from "java:org.opensearch.client.opensearch.core";
import { AppConfiguration } from "../configuration/AppConfiguration";
import { MovieServiceException } from "../exception/MovieServiceException";
import { Movie } from "./Movie";
import { MovieService } from "./MovieService";

@Singleton
export class MovieServiceImpl implements MovieService {

    constructor(private readonly appConfiguration: AppConfiguration,
                private readonly client: OpenSearchAsyncClient) {
    }

    async saveMovie(movie: Movie): Promise<string> {
        try {
            const indexResponse = await this.client.index(this.createIndexRequest(movie));
            const id = indexResponse.id();
            console.info(`Document for '${movie.title}' ${indexResponse.result()} successfully in ES. The id is: ${id}`);
            return id;
        } catch (e) {
            const errorMessage = `An exception occurred while indexing '${movie.title}'`;
            console.error(errorMessage);
            throw new MovieServiceException(errorMessage, { cause: e });
        }
    }

    private createIndexRequest(movie: Movie): IndexRequest<Movie> {
        return new IndexRequest.Builder<Movie>()
            .index(this.appConfiguration.moviesIndexName)
            .document(movie)
            .build();
    }

    async searchMovies(title: string): Promise<Movie | null> {
        try {
            const searchResponse = await this.client.search(s =>
                s.index(this.appConfiguration.moviesIndexName).query(q =>
                    q.match((m: MatchQuery.Builder) =>
                        m.field("title").query(fq => fq.stringValue(title)))), Movie);
            const hits = searchResponse.hits();
            console.info(`Searching for '${title}' took ${searchResponse.took()} and found ${hits.total()?.value()}`);
            for (const hit of hits.hits()) {
                return hit.source();
            }
            return null;
        } catch (e) {
            const errorMessage = `An exception occurred while searching for title '${title}'`;
            console.error(errorMessage);
            throw new MovieServiceException(errorMessage, { cause: e });
        }
    }
}
