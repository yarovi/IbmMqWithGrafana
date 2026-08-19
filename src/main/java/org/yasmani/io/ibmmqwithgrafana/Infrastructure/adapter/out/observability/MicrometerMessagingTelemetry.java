package org.yasmani.io.ibmmqwithgrafana.Infrastructure.adapter.out.observability;


import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.yasmani.io.ibmmqwithgrafana.Infrastructure.adapter.out.persistence.InMemoryMessageRepository;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessagingTelemetryPort;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;

@Component
@RequiredArgsConstructor
public class MicrometerMessagingTelemetry implements MessagingTelemetryPort {

  private final MeterRegistry meterRegistry;
  private final ObservationRegistry observationRegistry;
  private final InMemoryMessageRepository repository;
  @Override
  public void published() {
    Observation.createNotStarted(
            "greetings.publish",
            observationRegistry
        )
        .lowCardinalityKeyValue("messaging.system", "rabbitmq")
        .observe(() ->
            meterRegistry
                .counter("greetings.published")
                .increment()
        );
  }

  @Override
  public void consumed() {
    Observation.createNotStarted(
            "greetings.consume",
            observationRegistry
        )
        .lowCardinalityKeyValue(
            "messaging.system",
            "rabbitmq"
        )
        .observe(() ->
            meterRegistry
                .counter("greetings.consumed")
                .increment()
        );
  }

  @Override
  public void processingError() {
    meterRegistry
        .counter("greetings.processing.errors")
        .increment();
  }

  public void process(GreetingMessage message) {

    Observation.createNotStarted(
            "greetings.message.process",
            observationRegistry
        )
        .lowCardinalityKeyValue(
            "messaging.system",
            "rabbitmq"
        )
        .lowCardinalityKeyValue(
            "messaging.operation",
            "consume"
        )
        .observe(() -> {

          repository.save(message);

          meterRegistry
              .counter("greetings.consumed")
              .increment();
        });
  }
}
