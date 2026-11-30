package com.tuanistack.cranhua.auth;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class CookieSesionTest {

  private static final String SECRETO = "secreto-solo-para-tests-de-al-menos-32-bytes";

  @Test
  void porDefectoLaCookieEsStrict() {
    CookieSesion cookieSesion =
        new CookieSesion(null, new SesionProperties(SECRETO, Duration.ofHours(8), "Strict"));

    assertThat(cookieSesion.borrar().toString()).contains("SameSite=Strict", "Secure");
  }

  @Test
  void elSameSiteSaleDeLaConfiguracion() {
    CookieSesion cookieSesion =
        new CookieSesion(null, new SesionProperties(SECRETO, Duration.ofHours(8), "None"));

    assertThat(cookieSesion.borrar().toString()).contains("SameSite=None", "Secure", "HttpOnly");
  }
}
