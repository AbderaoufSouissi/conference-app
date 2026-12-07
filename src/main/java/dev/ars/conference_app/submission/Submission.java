package dev.ars.conference_app.submission;

import org.springframework.data.annotation.Id;

import java.time.OffsetDateTime;

public record Submission(
        @Id
        Long id,
        Long conferenceId,
        Long speakerId,
        String title,
        String description,
        Level level,
        Format format,
        Track track,
        Status status,
        OffsetDateTime submittedAt
) {
}
