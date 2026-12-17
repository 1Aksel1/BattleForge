package com.battleforge.backend.config;

import com.battleforge.backend.repository.BattleStateRepository;
import com.battleforge.backend.repository.RunRepository;
import com.battleforge.backend.shared.enums.BattleStatus;
import com.battleforge.backend.shared.enums.RunStatus;
import io.micrometer.core.aop.TimedAspect;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class GameMetricsConfig {

    private final RunRepository runRepository;
    private final BattleStateRepository battleStateRepository;
    private final MeterRegistry meterRegistry;

    @Bean
    public TimedAspect timedAspect(MeterRegistry meterRegistry) {
        return new TimedAspect(meterRegistry);
    }

    @PostConstruct
    void registerGauges() {

        Gauge.builder("battleforge_runs_active",
                () -> runRepository.countByStatus(RunStatus.ACTIVE))
                .description("Runs currently in progress")
                .register(meterRegistry);

        Gauge.builder("battleforge_battles_active",
                () -> battleStateRepository.countByStatus(BattleStatus.ACTIVE))
                .description("Battles currently in progress")
                .register(meterRegistry);

    }





}
