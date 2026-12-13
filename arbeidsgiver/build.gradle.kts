plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.arbeidsgiver.AppKt"
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.tbd.libs.azure)
    implementation(libs.tbd.libs.retry)
    implementation(libs.tbd.libs.spedisjon.client)

    testImplementation(libs.rapids.and.rivers.test)
    testImplementation(libs.mockk)
}
