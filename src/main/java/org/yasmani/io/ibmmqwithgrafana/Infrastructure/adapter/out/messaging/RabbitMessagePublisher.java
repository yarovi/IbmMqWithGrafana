package org.yasmani.io.ibmmqwithgrafana.Infrastructure.adapter.out.messaging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessagePublisherPort;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessagingTelemetryPort;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitMessagePublisher implements MessagePublisherPort {
  private final StreamBridge streamBridge;
  private final MessagingTelemetryPort telemetry;

  @Override
  public void publish(GreetingMessage message) {
    boolean sent = streamBridge.send(
        "greetings-out-0",
        message
    );
    log.info("sent greetings-out-0 {}", sent);

    if (sent) {
      telemetry.published();
      log.info("Sent greetings-out-0");
    }
  }
}
