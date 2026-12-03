plugins {
    kotlin("jvm") version "2.5.0"
    kotlin("plugin.serialization") version "2.5.0"
    application
}

group = "dev.tildejustin"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // https://mvnrepository.com/artifact/org.jetbrains.kotlinx/kotlinx-serialization-json
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
    // https://mvnrepository.com/artifact/org.eclipse.jgit/org.eclipse.jgit
    implementation("org.eclipse.jgit:org.eclipse.jgit:7.8.1.202611041320-r")
    // https://mvnrepository.com/artifact/io.github.z4kn4fein/semver
    implementation("io.github.z4kn4fein:semver:3.1.0")
    // https://mvnrepository.com/artifact/org.slf4j/slf4j-nop
    runtimeOnly("org.slf4j:slf4j-nop:2.0.20")
}

kotlin {
    jvmToolchain(25)
}

application {
    mainClass.set("dev.tildejustin.mcsr_meta.MainKt")
}