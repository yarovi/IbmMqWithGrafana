package org.yasmani.io.ibmmqwithgrafana;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class IbmMqWithGrafanaApplication {

  public static void main(String[] args) {
    SpringApplication.run(IbmMqWithGrafanaApplication.class, args);
  }

}
