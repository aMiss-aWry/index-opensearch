load("//tools/bzl:maven_jar.bzl", "maven_jar")

def external_plugin_deps():
    maven_jar(
        name = "jackson-core",
        artifact = "com.fasterxml.jackson.core:jackson-core:2.11.3",
        sha1 = "c2351800432bdbdd8284c3f5a7f0782a352aa84a",
    )
    
    TESTCONTAINERS_VERSION = "1.21.0"

    maven_jar(
        name = "testcontainers",
        artifact = "org.testcontainers:testcontainers:" + TESTCONTAINERS_VERSION,
        sha1 = "25dc3ded21baaf0695db41b4d99dfa0d185fb2df",
    )

    maven_jar(
        name = "opensearch-testcontainers",
        artifact = "org.opensearch:opensearch-testcontainers:4.1.0",
        sha1 = "6b83b1993af702160a4575d6e4c46fed0711d8aa",
    )

    maven_jar(
        name = "duct-tape",
        artifact = "org.rnorth.duct-tape:duct-tape:1.0.8",
        sha1 = "92edc22a9ab2f3e17c9bf700aaee377d50e8b530",
    )

    DOCKER_JAVA_VERS = "3.4.2"

    maven_jar(
        name = "docker-java-api",
        artifact = "com.github.docker-java:docker-java-api:" + DOCKER_JAVA_VERS,
        sha1 = "90aef34aa23575de51923c83771fbe378b2eb4e5",
    )

    maven_jar(
        name = "docker-java-transport",
        artifact = "com.github.docker-java:docker-java-transport:" + DOCKER_JAVA_VERS,
        sha1 = "e70abb944ff1fe7c25fbcdecd31c732772a07a6e",
    )

    maven_jar(
        name = "docker-java-transport-zerodep",
        artifact = "com.github.docker-java:docker-java-transport-zerodep:" + DOCKER_JAVA_VERS,
        sha1 = "784b535b8e294e699032abead0687b6773761e34",
    )

    # Match version used in docker-java-transport
    # https://search.maven.org/artifact/com.github.docker-java/docker-java-transport/3.4.2/pom
    maven_jar(
        name = "jna",
        artifact = "net.java.dev.jna:jna:5.13.0",
        sha1 = "1200e7ebeedbe0d10062093f32925a912020e747",
    )

    # Match jackson.version from docker-java
    # https://search.maven.org/artifact/com.github.docker-java/docker-java-parent/3.4.2/pom
    maven_jar(
        name = "jackson-annotations",
        artifact = "com.fasterxml.jackson.core:jackson-annotations:2.10.3",
        sha1 = "0f63b3b1da563767d04d2e4d3fc1ae0cdeffebe7",
    )

    maven_jar(
        name = "opensearch-rest-client",
        artifact = "org.opensearch.client:opensearch-rest-client:3.5.0",
        sha1 = "ce20c63ec9ab0e40ca59a452d3bd2e84348410ad",
    )

    maven_jar(
        name = "opensearch-java",
        artifact = "org.opensearch.client:opensearch-java:3.0.0",
        sha1 = "45f65088c3a356119dc63988a3a26c9cc0716e47",
    )

    maven_jar(
        name = "httpclient5",
        artifact = "org.apache.httpcomponents.client5:httpclient5:5.2.1",
        sha1 = "0c900514d3446d9ce5d9dbd90c21192048125440",
    )

    maven_jar(
        name = "httpcore5",
        artifact = "org.apache.httpcomponents.core5:httpcore5:5.4.2",
        sha1 = "346d5f65ff819510666541ba94b3abf747454916",
    )

    maven_jar(
        name = "reactive-streams",
        artifact = "org.reactivestreams:reactive-streams:1.0.4",
        sha1 = "3864a1320d97d7b045f729a326e1e077661f31b7",
    )

    maven_jar(
        name = "reactor-core",
        artifact = "io.projectreactor:reactor-core:3.7.4",
        sha1 = "3f258a092f83615275d2b58b1e71d0d172dc374e",
    )

    maven_jar(
        name = "httpcore5-h2",
        artifact = "org.apache.httpcomponents.core5:httpcore5-h2:5.3.3",
        sha1 = "72240efe9cf4683613f01bac5bca4fe6b06ba497",
    )

    maven_jar(
        name = "httpcore5-reactive",
        artifact = "org.apache.httpcomponents.core5:httpcore5-reactive:5.3.3",
        sha1 = "f74c083b25e61d721e0037065aae510d59edd060",
    )