# Build

This plugin is built with Bazel in-tree build. This plugin depends on the OpenSearch
REST Client for integration with an OpenSearch cluster. The REST client is licensed as
Apache v2 and is compatible with OpenSearch 3.x. See the [OpenSearch Java client
docs](https://opensearch.org/docs/latest/clients/java/) for more information.

## Build in Gerrit tree

Create a symbolic link of the repository source to the Gerrit source
tree plugins/index-opensearch directory, and the external_plugin_deps.bzl
dependencies linked to plugins/external_plugin_deps.bzl.

```sh
git clone https://gerrit.googlesource.com/gerrit
git clone https://gerrit.googlesource.com/modules/index-opensearch TODO: Use actual link - this repository not yet created
cd gerrit/plugins
ln -s ../../index-opensearch index-opensearch
ln -sf ../../index-opensearch/external_plugin_deps.bzl .
```

From the Gerrit source tree issue the command `bazelisk build plugins/index-opensearch`.

```sh
bazelisk build plugins/index-opensearch
```

The libModule jar file is created under `bazel-bin/plugins/index-opensearch/index-opensearch.jar`

## Integration test

There are two different ways to run tests for this module. You can either run only the tests
provided by the module or you can run all Gerrit core acceptance tests with the indexing backend set
to this module.

To run only the tests provided by this plugin:
```sh
bazelisk test plugins/index-opensearch/...
```

Gerrit acceptance tests allow the execution with an alternate implementation of
the indexing backend using the `GERRIT_INDEX_MODULE` environment variable.
```sh
bazelisk test --test_env=GERRIT_INDEX_MODULE=com.google.gerrit.opensearch.OpenIndexModule //...
```

Note: Integration tests require Docker to be available, as they spin up an OpenSearch container
using Testcontainers.

## IDE setup

This project can be imported into the Eclipse IDE.
Add the plugin name to the `CUSTOM_PLUGINS` and to the
`CUSTOM_PLUGINS_TEST_DEPS` set in Gerrit core in
`tools/bzl/plugins.bzl`, and execute:
```
  ./tools/eclipse/project.py
```

More information about Bazel can be found in the [Gerrit
documentation](../../../Documentation/dev-bazel.html).

[Back to @PLUGIN@ documentation index][index]

[index]: index.html