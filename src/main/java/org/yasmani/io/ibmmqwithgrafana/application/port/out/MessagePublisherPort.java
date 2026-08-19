package org.yasmani.io.ibmmqwithgrafana.application.port.out;

import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;

public interface MessagePublisherPort {
  void publish(GreetingMessage message);
}
