plugins {
	kotlin("jvm") version "2.2.20"
	
	application
}

group = "fr.vcernuta"
version = "1.0-SNAPSHOT"

application {
	mainClass = "fr.vcernuta.MainKt"
}

repositories {
	mavenCentral()
}

dependencies {
	testImplementation(kotlin("test"))
}

tasks.test {
	useJUnitPlatform()
}
kotlin {
	jvmToolchain(20)
}
