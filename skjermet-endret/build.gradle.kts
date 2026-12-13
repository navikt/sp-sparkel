plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.skjermetendret.AppKt"
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.tbd.libs.kafka)
    implementation(libs.sp.libs.logging)
    implementation(libs.sp.libs.record.consumer)

    testImplementation(libs.rapids.and.rivers.test)
    testImplementation(libs.sp.libs.testing)
}
