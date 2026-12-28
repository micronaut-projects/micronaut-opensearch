import { Movie } from "./Movie";

export interface MovieService {

    saveMovie(movie: Movie): Promise<string>;

    searchMovies(title: string): Promise<Movie | null>;
}
