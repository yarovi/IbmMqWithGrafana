package org.yasmani.io.ibmmqwithgrafana.Infrastructure.messageing.rabbit;


import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.domain.port.out.MessagePublisherPort;

@Component
@RequiredArgsConstructor
public class RabbitMessagePublishAdapter implements MessagePublisherPort {

  private final StreamBridge streamBridge;

  @Override
  public void publish(GreetingMessage message) {
    streamBridge.send("output", message);
  }


}

