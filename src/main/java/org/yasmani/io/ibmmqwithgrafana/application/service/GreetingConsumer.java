package org.yasmani.io.ibmmqwithgrafana.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.domain.port.out.MessageRepositoryPort;

import java.util.function.Consumer;

@Slf4j
@Component
@RequiredArgsConstructor
public class GreetingConsumer {

  private final MessageRepositoryPort repositoryPort;

  @Scheduled(fixedDelay = 5000)
  @Bean
  public Consumer<GreetingMessage> input() {
    return msg -> {
      log.info("Received message: " + msg);
      repositoryPort.save(msg);
    };
  }
}
