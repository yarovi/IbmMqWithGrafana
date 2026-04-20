package org.yasmani.io.ibmmqwithgrafana.domain.model;

import java.time.LocalDateTime;

public record GreetingMessage(String text, LocalDateTime createdAt) {}
