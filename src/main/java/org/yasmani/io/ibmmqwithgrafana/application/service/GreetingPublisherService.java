package org.yasmani.io.ibmmqwithgrafana.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yasmani.io.ibmmqwithgrafana.application.port.in.PublishGreetingUseCase;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessagePublisherPort;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;

@Service
@RequiredArgsConstructor
public class GreetingPublisherService implements PublishGreetingUseCase {

  private final MessagePublisherPort messagePublisherPort;
  @Override
  public void execute(GreetingMessage message) {
    messagePublisherPort.publish(message);
  }
}
