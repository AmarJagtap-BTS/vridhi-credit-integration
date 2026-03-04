package com.skaleup.credit.vridhi;
import org.junit.jupiter.api.Test;
import springfox.documentation.spring.web.plugins.Docket;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SwaggerConfigTest {

    @Test
    void apiBeanNotNull() {
        SwaggerConfig swaggerConfig = new SwaggerConfig();
        Docket docket = swaggerConfig.api();

        assertNotNull(docket);
    }
}
