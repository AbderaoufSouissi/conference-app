package dev.ars.conference_app.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ScheduleApiController {

    @GetMapping("/api/schedule")
    Schedule schedule() {
        return new Schedule("gamescom 2027", List.of(
                new Session("Opening Keynote: The Next Decade of Play",
                        "Lena Hartmann", "Hall 1 - Congress Main Stage", LocalDateTime.of(2027, 8, 25, 10, 0)),
                new Session("Designing Co-op Games That Players Actually Finish",
                        "Marcus Oyelaran", "Congress Room A", LocalDateTime.of(2027, 8, 25, 13, 30)),
                new Session("Building Worlds with Procedural Generation",
                        "Sofia Brandt", "Congress Room B", LocalDateTime.of(2027, 8, 25, 15, 0)),
                new Session("Indie Marketing on a Shoestring Budget",
                        "Tomasz Wieland", "Indie Arena Stage", LocalDateTime.of(2027, 8, 26, 10, 30))
        ));
    }
}