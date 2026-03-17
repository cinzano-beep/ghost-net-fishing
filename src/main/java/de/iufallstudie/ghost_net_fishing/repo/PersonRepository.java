package de.iufallstudie.ghost_net_fishing.repo;

import de.iufallstudie.ghost_net_fishing.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
