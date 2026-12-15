package uk.gov.justice.digital.hmpps.hmppsidentifyremandperiodsapi.config

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.time.LocalDate

class ObjectMapperConfigurationTest {

  private data class Dated(val date: LocalDate)

  private val objectMapper = WebClientConfiguration("", "", "", "").objectMapper()

  @Test
  fun `serialises and deserialises LocalDate`() {
    val json = objectMapper.writeValueAsString(Dated(LocalDate.of(2024, 1, 31)))

    assertThat(objectMapper.readValue(json, Dated::class.java)).isEqualTo(Dated(LocalDate.of(2024, 1, 31)))
  }
}
