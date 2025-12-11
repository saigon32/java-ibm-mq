package co.com.bancolombia.mq.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
//se tomaria del yml con el tag : adapter.mq
@ConfigurationProperties(prefix = "adapter.mq")
public class MQConfigConnection {
    private String user;
    private String ccdtUrl;
    private String jksUrl;
    //jksPassword se carga desde un secret manager aws
    private String jksPassword;

}
