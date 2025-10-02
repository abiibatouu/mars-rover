plugins {
    id("java")
    id("application")
    id("jacoco")                                     // + couverture
    id("org.barfuin.gradle.jacocolog") version "3.1.0" // + log couverture
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.20.0")

    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // + AssertJ
    testImplementation("org.assertj:assertj-core:3.27.3")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport) // génère le rapport après les tests
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
}

java {
    // toolchain {
    //     languageVersion.set(JavaLanguageVersion.of(21))
    // }

}

application {
    mainClass.set("fr.univ_amu.m1info.mars_rover.Main")
}
tasks.withType<Jar> {
    manifest { attributes["Main-Class"] = "fr.univ_amu.m1info.mars_rover.Main" }
}