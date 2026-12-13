plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.medlemskap.AppKt"
}

dependencies {
    implementation(project(":felles"))
    implementation(libs.tbd.libs.azure)
    implementation(libs.tbd.libs.retry)

    testImplementation(libs.rapids.and.rivers.test)
}
