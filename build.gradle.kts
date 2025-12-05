plugins {
    java
    id("org.springframework.boot") version "4.0.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
description = "banking"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    dependencies {
        // === Core Spring Boot ===
        implementation("org.springframework.boot:spring-boot-starter-web")
        implementation("org.springframework.boot:spring-boot-starter-logging")

        // === Validation ===
        implementation("org.springframework.boot:spring-boot-starter-validation")

        // === Documentation API (Swagger) ===
        implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.7.0")

        // === Génération d'identifiants ULID ===
        implementation("de.huxhorn.sulky:de.huxhorn.sulky.ulid:8.3.0")

        // === DB ===
        implementation("org.springframework.boot:spring-boot-starter-jdbc")
        implementation("org.springframework.boot:spring-boot-starter-liquibase")
        runtimeOnly("org.postgresql:postgresql")
        implementation("org.liquibase:liquibase-core")

        implementation("org.springframework.boot:spring-boot-starter-data-jpa")

        // === WRB ===
        implementation("org.springframework.boot:spring-boot-starter-thymeleaf")

        // === Tests ===
        testImplementation("org.springframework.boot:spring-boot-starter-test")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")

        // === JJWT (security) ===
        implementation("org.springframework.boot:spring-boot-starter-security")
        implementation("io.jsonwebtoken:jjwt-api:0.12.5")
        runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.5")
        runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.5")

    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
