import { ConfigurationProperties } from "java:io.micronaut.context.annotation";

@ConfigurationProperties("app")
export class AppConfiguration {

    constructor(readonly moviesIndexName: string) {
    }
}
