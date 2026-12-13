plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.institusjonsopphold.AppKt"
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.tbd.libs.azure)

    testImplementation(libs.rapids.and.rivers.test)
    testImplementation(libs.wiremock) { exclude(group = "junit") }
}
