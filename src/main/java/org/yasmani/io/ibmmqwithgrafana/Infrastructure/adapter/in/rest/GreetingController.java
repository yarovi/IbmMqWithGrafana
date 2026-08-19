package org.yasmani.io.ibmmqwithgrafana.Infrastructure.adapter.in.rest;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.yasmani.io.ibmmqwithgrafana.application.port.in.PublishGreetingUseCase;
import org.yasmani.io.ibmmqwithgrafana.application.port.out.MessagingTelemetryPort;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.application.port.in.GreetingMessagesUseCase;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/messages")
public class GreetingController {
  private final GreetingMessagesUseCase useCase;
  private final PublishGreetingUseCase publishUseCase;

  @GetMapping
  public List<GreetingMessage> getAll() {
    return useCase.execute();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.ACCEPTED)
  public void publish(
      @RequestBody GreetingMessage message
  ) {
    publishUseCase.execute(message);
  }
}
