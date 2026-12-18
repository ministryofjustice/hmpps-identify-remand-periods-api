plugins {
  id("uk.gov.justice.hmpps.gradle-spring-boot") version "11.1.3"
  kotlin("plugin.spring") version "2.5.0"
  kotlin("plugin.jpa") version "2.5.0"
  id("se.patrikerdes.use-latest-versions") version "0.2.19"
}

configurations {
  testImplementation {
    exclude(group = "org.junit.vintage")
  }
}

dependencies {
  // Spring boot dependencies
  implementation("org.springframework.boot:spring-boot-starter-security")
  implementation("org.springframework.boot:spring-boot-starter-webflux")
  implementation("org.springframework.boot:spring-boot-starter-oauth2-client")
  implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
  implementation("org.springframework.boot:spring-boot-starter-data-jpa")
  implementation("org.springframework.boot:spring-boot-starter-actuator")
  implementation("org.springframework.boot:spring-boot-starter-flyway")

  // Database dependencies
  runtimeOnly("org.flywaydb:flyway-core")
  runtimeOnly("org.flywaydb:flyway-database-postgresql")
  runtimeOnly("org.postgresql:postgresql:42.7.15")

  compileOnly("javax.servlet:javax.servlet-api:4.0.1")

  implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

  // OpenAPI
  implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1")

  // JWT
  implementation("io.jsonwebtoken:jjwt-api:0.13.0")
  runtimeOnly("io.jsonwebtoken:jjwt-impl:0.13.0")
  runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.13.0")

  // Test deps
  testImplementation("com.github.tomakehurst:wiremock-jre8-standalone:3.0.1")
  testImplementation("io.swagger.parser.v3:swagger-parser-v2-converter:2.1.49")
  testImplementation("org.testcontainers:testcontainers:2.0.5")
  testImplementation("org.testcontainers:postgresql:1.21.4")
  testImplementation("org.testcontainers:junit-jupiter:1.21.4")
  testImplementation("org.springframework.boot:spring-boot-webtestclient")
}

kotlin {
  jvmToolchain(25)
}

val testSuite = testing.suites.named<JvmTestSuite>("test")

tasks.named<Test>("test") {
  exclude("**/InitialiseDatabase.class")
}

tasks.register<Test>("initialiseDatabase") {
  testClassesDirs = files(testSuite.map { it.sources.output.classesDirs })
  classpath = files(testSuite.map { it.sources.runtimeClasspath })
  include("**/InitialiseDatabase.class")
  onlyIf { gradle.startParameter.taskNames.contains("initialiseDatabase") }
}

java {
  toolchain {
    languageVersion.set(JavaLanguageVersion.of(25))
  }
}
