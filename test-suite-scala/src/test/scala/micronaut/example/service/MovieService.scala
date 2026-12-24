package micronaut.example.service

trait MovieService:

  def saveMovie(movie: Movie): String

  def searchMovies(title: String): Option[Movie]
