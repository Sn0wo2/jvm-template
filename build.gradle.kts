plugins {
    kotlin("jvm") version "2.5.0"
    id("com.diffplug.spotless") version "8.12.0"
    id("com.gradleup.shadow") version "9.6.1"
    application
}

kotlin {
    jvmToolchain(27)
}

spotless {
    kotlin {
        ktfmt("0.64").kotlinlangStyle()
    }
    kotlinGradle {
        ktfmt("0.64").kotlinlangStyle()
    }
}

application {
    mainClass = "io.github.sn0wo2.MainKt"
}

version = providers.gradleProperty("releaseVersion").getOrElse("0.1.0-SNAPSHOT")

tasks.shadowJar {
    filesMatching("META-INF/*.kotlin_module") { duplicatesStrategy = DuplicatesStrategy.INCLUDE }
    archiveFileName = "${project.name}.jar"
    manifest.attributes("Implementation-Version" to project.version)
}

repositories {
    mavenCentral()
}
