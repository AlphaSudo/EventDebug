dependencies {
    implementation(project(":eventlens-core"))
    implementation(project(":eventlens-spi"))
    implementation("io.javalin:javalin:7.2.2")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.22.0")
    implementation("com.nimbusds:nimbus-jose-jwt:10.9.1")
    implementation("ch.qos.logback:logback-classic:1.5.34")
    implementation("io.micrometer:micrometer-core:1.16.5")
    implementation("io.micrometer:micrometer-registry-prometheus:1.16.5")
    testImplementation("com.fasterxml.jackson.core:jackson-databind:2.22.0")
    testImplementation(project(":eventlens-source-postgres"))
    testImplementation(project(":eventlens-source-mysql"))
    testImplementation("org.testcontainers:junit-jupiter:1.21.4")
    testImplementation("org.testcontainers:postgresql:1.21.4")
    testImplementation("org.testcontainers:mysql:1.21.4")
}

tasks.named("processResources") {
    dependsOn(":eventlens-ui:npmBuild")
}
