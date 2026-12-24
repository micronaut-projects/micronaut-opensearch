package micronaut.example.configuration

import io.micronaut.context.annotation.ConfigurationProperties

@ConfigurationProperties("app")
case class AppConfiguration(moviesIndexName: String)
