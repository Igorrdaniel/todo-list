package org.igor.model;

import java.time.LocalDate;
import java.util.UUID;

public record Task(Long id, String title, boolean completed, LocalDate date) {}
