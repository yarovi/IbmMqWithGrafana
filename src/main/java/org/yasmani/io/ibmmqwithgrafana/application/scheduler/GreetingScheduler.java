package org.yasmani.io.ibmmqwithgrafana.application.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.yasmani.io.ibmmqwithgrafana.domain.port.in.PublishGreetingUseCase;

@Component
@RequiredArgsConstructor
public class GreetingScheduler {
  private final PublishGreetingUseCase useCase;

  @Scheduled(cron = "*/2 * * * * *")
  public void run() {
    useCase.execute();
  }
}
