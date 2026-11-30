package org.project.wallet.config;

import lombok.Getter;
import lombok.Setter;
import org.project.wallet.service.impl.PinEncryptionServiceImpl;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.Base64;

@Getter
@Setter
@ConfigurationProperties(prefix = "app.security")
public class GenerateSecretKeyConfig {

    private String pinKey;

    @Bean
    public PinEncryptionServiceImpl pinEncryptionService() {

        byte[] key = Base64.getDecoder().decode(pinKey);
        return new PinEncryptionServiceImpl(key);
    }
}
