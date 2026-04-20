package org.yasmani.io.ibmmqwithgrafana.application.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.domain.port.in.PublishGreetingUseCase;
import org.yasmani.io.ibmmqwithgrafana.domain.port.out.MessagePublisherPort;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class GreetingService implements PublishGreetingUseCase {

  private final MessagePublisherPort publisher;

  @Override
  public void execute() {
    GreetingMessage msg = new GreetingMessage(
        "Hola desde cron",
        LocalDateTime.now()
    );

    publisher.publish(msg);
    log.debug("Published message: " + msg);
  }
}
