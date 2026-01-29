plugins {
    kotlin("jvm") version "2.2.0"
}

group = "com.redbadger"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.mockk:mockk:1.14.9")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(24)
}