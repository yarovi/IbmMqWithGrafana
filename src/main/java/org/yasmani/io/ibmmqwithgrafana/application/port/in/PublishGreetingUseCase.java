package org.yasmani.io.ibmmqwithgrafana.application.port.in;

import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;

public interface PublishGreetingUseCase {
  void execute(GreetingMessage message);
}
