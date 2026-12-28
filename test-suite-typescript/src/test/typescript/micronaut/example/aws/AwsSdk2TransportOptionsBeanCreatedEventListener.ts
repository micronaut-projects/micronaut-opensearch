import { OneObject } from "java:io.micronaut.context.typescript";
//tag::startclazz[]
import { BeanCreatedEvent, BeanCreatedEventListener } from "java:io.micronaut.context.event";
import { Singleton } from "java:jakarta.inject";
import { AwsSdk2TransportOptions } from "java:org.opensearch.client.transport.aws";

//end::startclazz[]
@OneObject // the test reads what the listener kept
//tag::startclazz[]
@Singleton
export class AwsSdk2TransportOptionsBeanCreatedEventListener implements BeanCreatedEventListener<AwsSdk2TransportOptions.Builder> {
//end::startclazz[]
    private invoked = false;
//tag::method[]

    onCreated(event: BeanCreatedEvent<AwsSdk2TransportOptions.Builder>): AwsSdk2TransportOptions.Builder {
        const builder = event.getBean();
//end::method[]
        this.invoked = true;
//tag::endmethod[]
        // Modify the builder here
        return builder;
    }
//end::endmethod[]

    isInvoked(): boolean {
        return this.invoked;
    }
//tag::endclazz[]
}
//end::endclazz[]
