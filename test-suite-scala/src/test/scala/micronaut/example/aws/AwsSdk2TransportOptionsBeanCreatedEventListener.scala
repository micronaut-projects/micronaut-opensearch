package micronaut.example.aws

//tag::startclazz[]
import io.micronaut.context.event.{BeanCreatedEvent, BeanCreatedEventListener}
import jakarta.inject.Singleton
import org.opensearch.client.transport.aws.AwsSdk2TransportOptions

@Singleton
class AwsSdk2TransportOptionsBeanCreatedEventListener
  extends BeanCreatedEventListener[AwsSdk2TransportOptions.Builder]:
//end::startclazz[]

  var invoked = false
//tag::method[]
  override def onCreated(event: BeanCreatedEvent[AwsSdk2TransportOptions.Builder]): AwsSdk2TransportOptions.Builder =
    val builder = event.getBean
//end::method[]
    invoked = true
//tag::endmethod[]
    // Modify the builder here
    builder
//end::endmethod[]
//tag::endclazz[]
//end::endclazz[]
