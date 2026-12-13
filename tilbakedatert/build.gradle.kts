plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.tilbakedatert.AppKt"
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.serialization.jackson3)

    testImplementation(libs.rapids.and.rivers.test)
}
