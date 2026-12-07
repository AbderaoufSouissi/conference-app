package dev.ars.conference_app.speaker;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpeakerRepository extends ListCrudRepository<Speaker, Long> {
}
