// Base convention for every Java module: toolchain, compiler flags and tests.
// Do not apply directly. Use strata.java-shared or strata.java-desktop.

plugins {
  `java-library`
}

// Version catalogs are not visible as type-safe accessors inside
// precompiled script plugins, so the catalog is looked up by name.
val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(21)
  }
}

tasks.withType<JavaCompile>().configureEach {
  options.encoding = "UTF-8"
  // -classfile: warnings about third-party class files (JOML ships Java 1.2
  // class files with type annotations) are not ours to fix.
  options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-serial", "-Xlint:-classfile", "-Werror"))
}

tasks.withType<Test>().configureEach {
  useJUnitPlatform()
}

dependencies {
  "testImplementation"(platform(libs.findLibrary("junit-bom").get()))
  "testImplementation"(libs.findLibrary("junit-jupiter").get())
  "testImplementation"(libs.findLibrary("assertj").get())
  "testRuntimeOnly"(libs.findLibrary("junit-launcher").get())
}
