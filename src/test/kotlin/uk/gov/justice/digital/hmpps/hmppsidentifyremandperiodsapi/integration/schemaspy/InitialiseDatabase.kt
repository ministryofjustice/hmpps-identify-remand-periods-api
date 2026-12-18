package uk.gov.justice.digital.hmpps.hmppsidentifyremandperiodsapi.integration.schemaspy

import org.junit.jupiter.api.Test
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles

@SpringBootTest
@ActiveProfiles("test")
class InitialiseDatabase {

  @Test
  fun `initialises database`() {
    log.debug("Database has been initialised")
  }

  private companion object {
    val log: Logger = LoggerFactory.getLogger(this::class.java)
  }
}
