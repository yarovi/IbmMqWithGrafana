package org.yasmani.io.ibmmqwithgrafana.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessageRepositoryPort;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessagingTelemetryPort;

@Service
@RequiredArgsConstructor
public class MessageProcessingService {

  private final MessageRepositoryPort repository;
  private final MessagingTelemetryPort telemetry;

  public void process(GreetingMessage message) {

    try {

      repository.save(message);

      telemetry.consumed();

    } catch (Exception exception) {

      telemetry.processingError();

      throw exception;
    }
  }
}
