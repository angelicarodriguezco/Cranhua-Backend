package com.tuanistack.cranhua.auth;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties(prefix = "app.sesion")
public record SesionProperties(
    String secreto, Duration duracion, @DefaultValue("Strict") String sameSite) {}
