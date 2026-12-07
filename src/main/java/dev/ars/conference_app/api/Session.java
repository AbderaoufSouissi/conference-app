package dev.ars.conference_app.api;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record Session(
        String title,
        String speaker,
        String room,
        LocalDateTime startsAt
)
{}
