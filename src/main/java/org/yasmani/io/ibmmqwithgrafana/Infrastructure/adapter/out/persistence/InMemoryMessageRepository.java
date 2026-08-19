package org.yasmani.io.ibmmqwithgrafana.Infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Repository;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessageRepositoryPort;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class InMemoryMessageRepository
    implements MessageRepositoryPort {

  private final List<GreetingMessage> store = new CopyOnWriteArrayList<>();

  @Override
  public void save(GreetingMessage message) {
    store.add(message);
  }

  @Override
  public List<GreetingMessage> findAll() {
    return store;
  }
}