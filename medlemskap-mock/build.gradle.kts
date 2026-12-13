plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.sparkel.medlemskapmock.AppKt"
}

dependencies {
    implementation(project(":felles"))

    testImplementation(libs.rapids.and.rivers.test)
}
