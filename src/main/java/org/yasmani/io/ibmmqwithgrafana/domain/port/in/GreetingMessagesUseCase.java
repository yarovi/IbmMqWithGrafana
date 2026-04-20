package org.yasmani.io.ibmmqwithgrafana.domain.port.in;

import org.springframework.stereotype.Service;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import java.util.List;

public interface GreetingMessagesUseCase {
  List<GreetingMessage> execute();
}
