package org.demo.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.session.SessionAutoConfiguration;
import org.springframework.boot.test.context.runner.WebApplicationContextRunner;
import org.springframework.boot.web.servlet.context.AnnotationConfigServletWebApplicationContext;
import org.springframework.session.web.http.DefaultCookieSerializer;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class SessionDefaultCookieSerializerTest {

    private WebApplicationContextRunner contextRunner = new WebApplicationContextRunner(
            AnnotationConfigServletWebApplicationContext::new
    ).withConfiguration(AutoConfigurations.of(SessionAutoConfiguration.class));

    @Test
    void runTest() {
        this.contextRunner.run((context) -> {
            DefaultCookieSerializer defaultCookieSerializer = context.getBean(DefaultCookieSerializer.class);
            String sameSite = (String) ReflectionTestUtils.getField(defaultCookieSerializer, "sameSite");
            assertThat(sameSite).isEqualTo("Lax");
        });
    }
}
