package de.iufallstudie.ghost_net_fishing.config;

import de.iufallstudie.ghost_net_fishing.domain.GhostNet;
import de.iufallstudie.ghost_net_fishing.repo.GhostNetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DevDataLoader {
    @Bean
    CommandLineRunner loadDemoNets(GhostNetRepository nets) {
        return args -> {
            if (nets.count() == 0) {
                nets.save(new GhostNet(48.137, 11.575, 120.0));
                nets.save(new GhostNet(47.376, 8.541, 80.0));
                nets.save(new GhostNet(47.376, 8.541, 81.0));
            }
        };
    }
}
