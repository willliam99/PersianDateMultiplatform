import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidKmpLibrary)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlinSerialization)
    id("org.jetbrains.dokka") version "2.3.1"
    id("com.vanniktech.maven.publish") version "0.37.0"
    id("maven-publish")
    signing
}

group = "io.github.faridsolgi"
version = "0.2.3"

kotlin {
    android {
        namespace = "io.github.faridsolgi.persianDateTime"
        compileSdk {
            version = release(version = libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    jvm {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    iosX64()
    iosArm64()
    iosSimulatorArm64()
    linuxX64()

    js {
        browser()
        nodejs()
    }

    wasmJs {
        browser()
        nodejs()
        d8()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.datetime)
            implementation(libs.kotlinx.serializationJson)
        }

        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

// javadoc jar با dokka
tasks.register<Jar>("javadocJar") {
    dependsOn(tasks.dokkaHtml)
    archiveClassifier.set("javadoc")
    from(tasks.dokkaHtml.flatMap { it.outputDirectory })
}

tasks.named("publishKotlinMultiplatformPublicationToMavenLocal") {
    dependsOn("signKotlinMultiplatformPublication")
    dependsOn("signJvmPublication")
    dependsOn("signWasmJsPublication")
    dependsOn("signAndroidReleasePublication")
}

signing {
    useInMemoryPgpKeys(
        System.getenv("MAVEN_KEY_ID"),
        System.getenv("MAVEN_SECRET_KEY"),
        System.getenv("MAVEN_GPG_PASSWORD")
    )
    sign(publishing.publications)
}

tasks.withType<PublishToMavenLocal>().configureEach {
    dependsOn(tasks.withType<Sign>())
}

// مطمئن شو هر publication سورس + javadoc داره
mavenPublishing {
    publishToMavenCentral()
    signAllPublications()
    coordinates(group.toString(), "persianDateTime", version.toString())


    pom {
        name = "Persian Date Multiplatform"
        description = "A Kotlin Multiplatform library for Persian (Jalali) dates."
        inceptionYear = "2025"
        url = "https://github.com/faridsolgi/PersianDateMultiplatform"
        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
            }
        }
        developers {
            developer {
                id.set("github")
                name.set("Farid Solgi")
                email.set("solgifarid@gmail.com")
            }
        }
        scm {
            connection.set("scm:git:git://github.io/github/PersianDateMultiplatform.git")
            developerConnection.set("scm:git:ssh://github.io:github/PersianDateMultiplatform.git")
            url.set("https://github.com/faridsolgi/PersianDateMultiplatform")
        }
    }
}