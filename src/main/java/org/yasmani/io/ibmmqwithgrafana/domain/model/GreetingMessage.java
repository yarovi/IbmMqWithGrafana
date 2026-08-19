package org.yasmani.io.ibmmqwithgrafana.domain.model;

import java.time.Instant;

public record GreetingMessage(
    String id,
    String message,
    Instant createdAt
) {}
