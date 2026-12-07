package com.accounting.pl;

import org.springframework.boot.autoconfigure.SpringBootApplication;

// Test-only bootstrap: pl is a library, so its @SpringBootTest and @DataJpaTest tests need a configuration to find.
@SpringBootApplication
class PlTestApplication {
}
