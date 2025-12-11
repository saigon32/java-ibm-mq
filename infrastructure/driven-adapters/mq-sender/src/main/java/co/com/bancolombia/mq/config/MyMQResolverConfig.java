package co.com.bancolombia.mq.config;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import co.com.bancolombia.commons.jms.mq.config.MQSpringResolver;

@Configuration
public class MyMQResolverConfig {

    @Bean
    @Primary
    public MQSpringResolver mqSpringResolver(BeanFactory beanFactory) {
        return new MQSpringResolver(beanFactory); // <-- CORRECTO
    }
}