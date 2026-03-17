package de.iufallstudie.ghost_net_fishing.repo;

import de.iufallstudie.ghost_net_fishing.domain.GhostNet;
import de.iufallstudie.ghost_net_fishing.domain.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GhostNetRepository extends JpaRepository<GhostNet, Long> {
    List<GhostNet> findByStatusIn(List<Status> statuses);
}
