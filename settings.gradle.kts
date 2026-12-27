pluginManagement {
	plugins {
		kotlin("jvm") version providers.gradleProperty("kotlinVersion").getOrElse("2.5.0")
	}
}

plugins {
	id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "jvm-template"
