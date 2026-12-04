import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins { id("gg.grounds.velocity-conventions") }

repositories {
    maven {
        url = uri("https://maven.pkg.github.com/groundsgg/*")
        credentials {
            username = providers.gradleProperty("github.user").get()
            password = providers.gradleProperty("github.token").get()
        }
    }
}

dependencies {
    implementation(project(":common"))
    implementation("gg.grounds:library-i18n:0.5.0")

    testCompileOnly("com.velocitypowered:velocity-api:3.5.0-SNAPSHOT")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.3")
    testRuntimeOnly("com.velocitypowered:velocity-api:3.5.0-SNAPSHOT")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("net.kyori:adventure-text-minimessage:4.17.0")
}

tasks.named<ShadowJar>("shadowJar") {
    // Published as `plugin-grounds-platform-velocity-<version>-all.jar` — the
    // velocity image downloads this (distinct from the paper artifact).
    archiveBaseName.set("plugin-grounds-platform-velocity")
    archiveVersion.set(project.version.toString())
    archiveClassifier.set("all")
    relocate("kotlin", "gg.grounds.platform.shaded.kotlin")
    relocate("kotlinx", "gg.grounds.platform.shaded.kotlinx")
    relocate("com.squareup.moshi", "gg.grounds.platform.shaded.moshi")
    relocate("okio", "gg.grounds.platform.shaded.okio")
    mergeServiceFiles()
}
