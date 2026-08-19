package org.yasmani.io.ibmmqwithgrafana.application.port.out;

public interface MessagingTelemetryPort {
  void published();

  void consumed();

  void processingError();
}
