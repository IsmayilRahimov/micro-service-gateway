package az.company.microservicediscovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class MicroServiceDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroServiceDiscoveryApplication.class, args);
    }

}
