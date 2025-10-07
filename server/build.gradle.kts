plugins {
    application
    java
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories { mavenCentral() }

dependencies {
// HTTP client to talk to GraphHopper server
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // Optional: embed GH core if you want in-process routing/matrix later
    implementation("com.graphhopper:graphhopper-core:10.2")

    // jsprit VRP solver
    implementation("com.graphhopper:jsprit-core:1.9.0-beta.12")

    // JSON
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.1")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

application {
    mainClass.set("com.purpletie.App")
}

tasks.test {
    useJUnitPlatform()
}