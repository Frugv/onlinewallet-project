package org.project.owner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.security.servlet.ManagementWebSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
// SecurityAutoConfiguration исключён: в owner-service пока нет аутентификации.
// Но spring-security лежит в classpath через base-service-dependencies, поэтому вместе с ним
// приходится исключать и ManagementWebSecurityAutoConfiguration — иначе actuator пытается
// построить management-цепочку фильтров, не находит HttpSecurity и контекст не стартует.
@SpringBootApplication (exclude = { SecurityAutoConfiguration.class, ManagementWebSecurityAutoConfiguration.class })
@EnableFeignClients(basePackages = "org.project.wallet.api")
@ConfigurationPropertiesScan
@EnableJpaAuditing
@EnableJpaRepositories
public class OwnerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OwnerServiceApplication.class, args);
    }

}
