package org.yasmani.io.ibmmqwithgrafana.Infrastructure.adapter.in.messaging;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.yasmani.io.ibmmqwithgrafana.application.service.MessageProcessingService;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;

import java.util.function.Consumer;

@Component
@AllArgsConstructor
@Slf4j
public class GreetingConsumer {
  private final MessageProcessingService service;

  @Bean
  public Consumer<GreetingMessage> input() {
    return message -> {

      log.info(
          "Greeting received id={} message={}",
          message.id(),
          message.message()
      );

      service.process(message);
    };
  }
}
