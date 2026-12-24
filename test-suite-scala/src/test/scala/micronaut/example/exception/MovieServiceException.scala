package micronaut.example.exception

class MovieServiceException(message: String, cause: Throwable) extends RuntimeException(message, cause)
