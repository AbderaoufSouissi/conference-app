package dev.ars.conference_app.speaker;

import org.springframework.data.annotation.Id;

public record Speaker(
        @Id
        Long id,
        String name,
        String email,
        String jobTitle,
        String company,
        String bio,
        String githubUsername,
        String avatarUrl
) {
}
