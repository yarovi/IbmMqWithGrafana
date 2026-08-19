package org.yasmani.io.ibmmqwithgrafana.application.port.in;

import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import java.util.List;

public interface GreetingMessagesUseCase {
  List<GreetingMessage> execute();
}
