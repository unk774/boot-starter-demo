package org.unk774.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.unk774.filter.RequestCounterFilterChain;
@Configuration
@EnableConfigurationProperties(CounterProperties.class)
public class CounterConfig {

    @Bean
    @ConditionalOnMissingBean
    public RequestCounterFilterChain weatherService(CounterProperties properties) {
        return new RequestCounterFilterChain(properties);
    }

}
