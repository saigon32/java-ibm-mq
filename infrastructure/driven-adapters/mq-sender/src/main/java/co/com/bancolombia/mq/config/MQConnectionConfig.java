package co.com.bancolombia.mq.config;

import co.com.bancolombia.commons.jms.security.SSLContextUtils;
import com.ibm.mq.jakarta.jms.MQConnectionFactory;
import com.ibm.mq.spring.boot.MQConfigurationProperties;
import com.ibm.msg.client.jakarta.jms.JmsFactoryFactory;
import com.ibm.msg.client.jakarta.wmq.common.CommonConstants;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSException;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.net.ssl.SSLSocketFactory;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import static com.ibm.msg.client.jakarta.jms.JmsConstants.JAKARTA_WMQ_PROVIDER;
import static com.ibm.msg.client.jakarta.wmq.common.CommonConstants.*;

@Configuration
@EnableConfigurationProperties(MQConfigurationProperties.class)
public class MQConnectionConfig {

    @Bean
    public ConnectionFactory getMyConnectionFactory(MQConfigurationProperties mqProperties, MQConfigConnection properties) throws JMSException, MalformedURLException {

        /*URL ccdtUrl = new File(properties.getCcdtUrl()).toURI().toURL();
        SSLSocketFactory sslSocketFactory = SSLContextUtils
                .buildSSLContextFromJks(properties.getJksUrl(), properties.getJksPassword())
                .getSocketFactory();*/


        System.setProperty("com.ibm.mq.cfg.useIBMCipherMappings", "false");
        JmsFactoryFactory ff = JmsFactoryFactory.getInstance(JAKARTA_WMQ_PROVIDER);
        MQConnectionFactory mqConnectionFactory = (MQConnectionFactory) ff.createConnectionFactory();
        mqConnectionFactory.setIntProperty(WMQ_CONNECTION_MODE, WMQ_CM_CLIENT);
        mqConnectionFactory.setTransportType(WMQ_CM_CLIENT);
        mqConnectionFactory.setClientReconnectOptions(WMQ_CLIENT_RECONNECT);

        mqConnectionFactory.setStringProperty(WMQ_QUEUE_MANAGER, mqProperties.getQueueManager());
        mqConnectionFactory.setStringProperty(WMQ_CHANNEL, mqProperties.getChannel());
        mqConnectionFactory.setStringProperty(USERID, mqProperties.getUser());
        mqConnectionFactory.setStringProperty(PASSWORD, mqProperties.getPassword());

        //lo dejamos indicado como conexion via ccdt
//        mqConnectionFactory.setCCDTURL(ccdtUrl);
//        mqConnectionFactory.setSSLSocketFactory(sslSocketFactory);


        return mqConnectionFactory;
    }
}
