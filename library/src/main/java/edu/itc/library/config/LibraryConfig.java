package edu.itc.library.config;

import edu.itc.library.domain.DailyFeePolicy;
import edu.itc.library.domain.FeePolicy;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LibraryConfig {
    @Bean
    FeePolicy feePolicy() {
        return new DailyFeePolicy();
    }

    @Bean
    Clock clock() {
        return Clock.systemDefaultZone();
    }
}
