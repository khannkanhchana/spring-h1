package co.isatd.spring_boot;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "app-config")
@Getter
@Setter
public class AppProperties {
    private String name;
    private String description;
    private String version;
    private Security security;
    private Kafka kafka;

    @Getter
    @Setter
    public static class Security{
        private String jwtSecret;
        private int expiration;
    }


    @Getter
    @Setter
    public static class Kafka{
        private String topic;
        private int count;

    }


}

