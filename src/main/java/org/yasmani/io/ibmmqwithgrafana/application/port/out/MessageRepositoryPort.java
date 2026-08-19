package org.yasmani.io.ibmmqwithgrafana.application.port.out;

import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import java.util.List;

public interface MessageRepositoryPort {
  void save(GreetingMessage message);
  List<GreetingMessage> findAll();

}
