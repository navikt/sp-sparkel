plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.oppgaveendret.AppKt"
}

// Containeren har 1 GiB minne, og JVM-en bruker rundt 400 MiB utenfor heapen. Med standardverdien på 75 % kan heapen
// derfor vokse så mye at containeren blir OOM-drept. Appen trenger under 100 MiB heap, så 40 % (rundt 410 MiB) er nok.
jib {
    container {
        jvmFlags = listOf("-XX:MaxRAMPercentage=40")
    }
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.tbd.libs.kafka)
    implementation(libs.sp.libs.logging)

    testImplementation(libs.rapids.and.rivers.test)
    testImplementation(libs.sp.libs.testing)
}
