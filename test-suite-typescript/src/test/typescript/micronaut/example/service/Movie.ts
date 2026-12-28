import { JsonProperty } from "java:com.fasterxml.jackson.annotation";
import { Introspected } from "java:io.micronaut.core.annotation";

@Introspected
export class Movie {

    constructor(@JsonProperty("imdb") readonly imdb: string, @JsonProperty("title") readonly title: string) {
    }
}
