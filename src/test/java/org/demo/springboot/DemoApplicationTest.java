package org.demo.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.session.web.http.DefaultCookieSerializer;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class DemoApplicationTest {

    @Autowired
    private DefaultCookieSerializer defaultCookieSerializer;

    @Test
    void  contextLoads() {
        String sameSite = (String) ReflectionTestUtils.getField(defaultCookieSerializer, "sameSite");
        assertThat(sameSite).isEqualTo("Lax");
    }

}