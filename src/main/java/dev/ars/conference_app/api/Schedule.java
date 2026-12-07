package dev.ars.conference_app.api;

import java.util.List;

public record Schedule(
        String conference,
        List<Session> sessions
) {
}
