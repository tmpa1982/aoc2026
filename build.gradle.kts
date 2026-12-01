plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "aoc.MainKt"
}

// The installed JDK is 27, but Kotlin 2.4 can only target up to JVM 26.
// Pin both targets explicitly: Kotlin's JVM-target validation needs them to match, and
// leaving Kotlin's unset makes it warn on every build that it is falling back to 26.
java {
    targetCompatibility = JavaVersion.toVersion(26)
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_26
    }
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}
