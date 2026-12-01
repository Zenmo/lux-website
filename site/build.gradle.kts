import com.github.gradle.node.npm.task.NpmTask
import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication
import kotlinx.html.link
import org.gradle.api.internal.tasks.DefaultTaskContainer.TaskCreatingProvider
import org.gradle.api.tasks.testing.logging.TestLogEvent
import org.jetbrains.kotlin.gradle.dsl.JsModuleKind

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    kotlin("plugin.serialization")
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kobweb.application)
    alias(libs.plugins.kobwebx.markdown)
    id("com.github.node-gradle.node") version "7.1.0"
    id("energy.lux.prerender")
}

group = "energy.lux.frontend"
version = "1.0.0"

val LUX_DOMAIN = System.getenv("LUX_DOMAIN") ?: "lux.localhost:8080"
val ZENMO_DOMAIN = System.getenv("ZENMO_DOMAIN") ?: "zenmo.localhost:8080"
/** @see [SiteGlobals.SUBDOMAIN_SEPARATOR] */
val SUBDOMAIN_SEPARATOR = System.getenv("SUBDOMAIN_SEPARATOR") ?: "."

val BACKEND_URL = System.getenv("BACKEND_URL") ?: "http://localhost:9000"
val ORCHESTRATOR_URL = System.getenv("ORCHESTRATOR_URL") ?: "https://orchestrator.test.lux.energy"
val jsSrc = "$BACKEND_URL/main.export.mjs"

kobweb {
    app {
        index {
            head.add {
                link(rel = "stylesheet", href = "/fonts/faces.css")
            }
            scriptAttributes.put("type", "module")
            scriptAttributes.put("src", jsSrc)
        }

        globals.putAll(
            mapOf(
                "version" to project.version.toString(),
                "BACKEND_URL" to BACKEND_URL,
                "ORCHESTRATOR_URL" to ORCHESTRATOR_URL,
                "LUX_DOMAIN" to LUX_DOMAIN,
                "ZENMO_DOMAIN" to ZENMO_DOMAIN,
                "SUBDOMAIN_SEPARATOR" to SUBDOMAIN_SEPARATOR,
            )
        )
    }
}

kotlin {
    compilerOptions {
        compilerOptions.freeCompilerArgs.add("-Xir-per-file")
        compilerOptions.freeCompilerArgs.add("-Xir-minimized-member-names=false")
        freeCompilerArgs.add("-Xexplicit-backing-fields")
    }

    // This example is frontend only. However, for a fullstack app, you can uncomment the includeServer parameter
    // and the `jvmMain` source set below.
    configAsKobwebApplication("zenmo-site" /*, includeServer = true*/)

    js {
        browser {
            testTask {
                testLogging {
                    showStandardStreams = true
                    setEvents(TestLogEvent.entries - TestLogEvent.STARTED)
                }
                useKarma {
                    useChromiumHeadless()
                }
            }
        }
        // Use binaries.library() instead of binaries.exectable()
        // We will use Rollup to bundle instead of the default Webpack
        binaries.library()
        useEsModules()
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions.target = "es2015"
                compilerOptions.moduleKind = JsModuleKind.MODULE_ES
            }
        }
    }

    sourceSets {
        all {
            languageSettings.optIn("kotlin.js.ExperimentalJsExport")
            languageSettings.optIn("kotlin.uuid.ExperimentalUuidApi")
        }

        val wrappersVersion = "2025.6.5"

        jsMain.dependencies {
            implementation(project(":shared"))
            implementation("org.jetbrains.kotlin-wrappers:kotlin-web:${wrappersVersion}")
            implementation("org.jetbrains.kotlin-wrappers:kotlin-js:${wrappersVersion}")
            implementation("org.jetbrains.kotlin-wrappers:kotlin-browser-js:${wrappersVersion}")
            implementation(libs.compose.runtime)
            implementation(libs.compose.html.core)
            implementation(libs.kobweb.core)
            implementation(libs.kobweb.silk)
            implementation(libs.silk.icons.mdi)
            implementation(libs.silk.icons.fa)
            implementation(libs.kobwebx.markdown)
            implementation(libs.viewmodel.compose)
            implementation(npm(project.rootProject.file("js-libs/@zenmo/anylogic-cloud-client")))
            implementation(npm(project.rootProject.file("js-libs/@zenmo/oss-gis-map")))
            implementation(npm("@zenmo/lux-orchestrator-client", "0.2.0"))
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }

        val jsTest by getting {
            dependencies {
                implementation(kotlin("test-js"))
                implementation("org.jetbrains.compose.html:html-test-utils:${libs.versions.compose.html.get()}")
            }
        }

    }
}

node {
    nodeProjectDir = file("$projectDir/rollup")
}

tasks.register<NpmTask>("npmRollup") {
    args = listOf("run", "rollup")
    dependsOn("npmInstall", "jsBrowserProductionLibraryDistribution")
    tasks.named<DefaultTask>("assemble").get().dependsOn(this)
}

val mainFunctionName = "kobwebMain"

/**
 * We need control over when to execute the main function
 * so that it's not executed server-side when reading the AccessPolicy.
 * To have that we need to rename it.
 */
tasks.register("replaceMainFunction") {
    notCompatibleWithConfigurationCache("Looks like gradle can't serialize the callback")
    dependsOn("kobwebGenSiteEntry")
    tasks.named<DefaultTask>("compileKotlinJs").get().dependsOn(this)

    doLast {
        val file = project.layout.buildDirectory.file("generated/kobweb/app/src/jsMain/kotlin/main.kt").get().asFile
        val content = file.readText()
        file.writeText(
            content.replace(
                "public fun main()",
                """
                @JsExport
                val accessPolicy = energy.lux.site.shared.AccessPolicy.Public()
            
                @JsExport public fun $mainFunctionName()
                """.trimIndent()
            )
        )
    }
}

tasks.register("replaceScriptTag") {
    notCompatibleWithConfigurationCache("Looks like gradle can't serialize the callback")
    dependsOn("kobwebGenSiteIndex")

    tasks.named<DefaultTask>("kobwebCopySupplementalResources").get().dependsOn(this)
    tasks.named<DefaultTask>("kobwebStart").get().dependsOn(this)

    doLast {
        val file =
            project.layout.buildDirectory.file("generated/kobweb/app/src/jsMain/resources/index.html").get().asFile
        val content = file.readText()
        val newContent = content
            .replace(
                Regex("<script.*src=\"${Regex.escape(jsSrc)}\".*></script>"),
                """
                    <script type="module" crossorigin="use-credentials">
                    import {$mainFunctionName} from "$jsSrc"
                    $mainFunctionName()
                    </script>
                """.trimIndent()
            )

        file.writeText(newContent)
    }
}

// kobwebCopySupplementalResources is the one we want for production!!!

val webpackTasksToRemove = setOf(
    "jsBrowserDevelopmentWebpack",
    "jsBrowserProductionWebpack",
    // this depends on jsBrowserProductionWebpack
    // but I'm unable to remove that dependency.
    // It seems a special kind of copy task.
    "jsBrowserDistribution",
)

webpackTasksToRemove.forEach {
    tasks.named(it) {
        enabled = false
    }
}

project.afterEvaluate {
    // replace Webpack tasks with Rollup task
    tasks.forEach { task ->
        val newDependsOn = task.dependsOn.filterNot {
            return@filterNot (it is TaskCreatingProvider<*> && it.type == org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpack::class.java)
                    || (it is TaskProvider<*> && it.name in webpackTasksToRemove)
                    || (it is String && it in webpackTasksToRemove)
        }

        if (task.dependsOn.size != newDependsOn.size) {
            task.setDependsOn(newDependsOn)
            task.dependsOn("npmRollup")
        }
    }
}

/**
 * Pre-render pages to static HTML.
 * Run after a release build: ./gradlew site:preRender -PkobwebBuildTarget=RELEASE
 *
 * Pages are visited under their real host name (DomainRoutes picks the site from it).
 * The task answers those requests from the build output, so no server or backend has to run.
 */
tasks.named<energy.lux.prerender.PreRenderTask>("preRender") {
    dependsOn("npmRollup", "jsProcessResources")
    // Render with the protocol the site is served on (https when deployed), because some pages
    // put window.location.protocol into links. Requests to the site and BACKEND_URL are answered by the task.
    val siteProtocol = BACKEND_URL.substringBefore("://")
    // The first page to render. The list of all pages comes from PrerenderUrls.kt.
    startUrls.set(listOf("$siteProtocol://$LUX_DOMAIN/nl/"))
    pageListModuleUrl.set("$BACKEND_URL/PrerenderUrls.export.mjs")
    staticDir.set(layout.buildDirectory.dir("processedResources/js/main/public"))
    jsDir.set(layout.buildDirectory.dir("rollup"))
    jsBaseUrl.set(BACKEND_URL)
}
