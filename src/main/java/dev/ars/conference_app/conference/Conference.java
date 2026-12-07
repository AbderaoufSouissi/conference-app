package dev.ars.conference_app.conference;

import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record Conference(
        @Id
        Long id,
        String name,
        String city,
        String venue,
        String timeZone,
        LocalDate startsOn,
        LocalDate endsOn,
        OffsetDateTime cfpOpensAt,
        OffsetDateTime cfpClosesAt
) {
}
