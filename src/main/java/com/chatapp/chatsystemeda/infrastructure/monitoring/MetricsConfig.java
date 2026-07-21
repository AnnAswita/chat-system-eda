package com.chatapp.chatsystemeda.infrastructure.monitoring;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {

    @Bean
    public MeterRegistryCustomizer meterRegistryCustomizer() {
        return new MeterRegistryCustomizer();
    }

    public static class MeterRegistryCustomizer {
        public void customize(MeterRegistry registry) {
            registry.config().commonTags("app", "chat-system-eda");
        }
    }
}
