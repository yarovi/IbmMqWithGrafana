package org.yasmani.io.ibmmqwithgrafana.application.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.domain.port.in.GreetingMessagesUseCase;
import org.yasmani.io.ibmmqwithgrafana.domain.port.out.MessageRepositoryPort;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageQueryService implements GreetingMessagesUseCase {

  private final MessageRepositoryPort repository;

  @Override
  public List<GreetingMessage> execute() {
    return repository.findAll();
  }
}
