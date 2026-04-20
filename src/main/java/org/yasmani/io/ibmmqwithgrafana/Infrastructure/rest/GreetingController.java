package org.yasmani.io.ibmmqwithgrafana.Infrastructure.rest;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yasmani.io.ibmmqwithgrafana.domain.model.GreetingMessage;
import org.yasmani.io.ibmmqwithgrafana.domain.port.in.GreetingMessagesUseCase;
import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/messages")
public class GreetingController {
  private final GreetingMessagesUseCase useCase;

  @GetMapping
  public List<GreetingMessage> getAll() {
    return useCase.execute();
  }
}
