package org.yasmani.io.ibmmqwithgrafana.Infrastructure.metrics;


import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class MessagingMetrics {
  private final MeterRegistry registry;

  public MessagingMetrics(MeterRegistry registry) {
    this.registry = registry;
  }

  public void incrementPublished() {
    registry.counter("greetings.published").increment();
  }
}
