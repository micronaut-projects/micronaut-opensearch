package micronaut.example.service

import com.fasterxml.jackson.annotation.{JsonCreator, JsonProperty}
import io.micronaut.core.annotation.Introspected

import scala.annotation.meta.{getter, param}

@Introspected
case class Movie @JsonCreator() (
  @(JsonProperty @param @getter)("imdb") imdb: String,
  @(JsonProperty @param @getter)("title") title: String
)
