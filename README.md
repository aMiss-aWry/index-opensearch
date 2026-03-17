# Index backend for Gerrit, based on ElasticSearch

Indexing backend libModule for [Gerrit Code Review](https://gerritcodereview.com)
based on [ElasticSearch](https://www.elastic.co/elasticsearch/).

This module was originally part of Gerrit core and then extracted into a separate
component from v3.5.0-rc3 as part of [Change-Id: Ib7b5167ce](https://gerrit-review.googlesource.com/c/gerrit/+/323676).

Note that, ElasticSearch source code is no longer Apache 2.0-licensed for versions
7.11 and newer. See ElasticSearch [2021 license change](https://www.elastic.co/pricing/faq/licensing)
for more information.

## How to build

This libModule is built like a Gerrit in-tree plugin, using Bazelisk. See the
[build instructions](src/main/resources/Documentation/build.md) for more details.

## Setup

See the [setup instructions](src/main/resources/Documentation/setup.md) for how to install the
index-opensearch module.

For further information and supported options, refer to the [config](src/main/resources/Documentation/config.md)
documentation.

## Integration test

This libModule runs tests like a Gerrit in-tree plugin, using Bazelisk. See the
[test instructions](src/main/resources/Documentation/build.md#Integration-test) for more details.

-----

# Temporary notes in README (before adding to gerrit-review):

## Why a separate module?

Although OpenSearch originated as a fork of Elasticsearch 7.10.2 and
maintains API compatibility at the REST level, the two projects have
diverged in ways that make a single shared module impractical. For
example, client library incompatibility.

## Implementation notes

The module follows the same structure as index-elasticsearch:

- AbstractOpenIndex provides the core index operations over the
  OpenSearch REST client
- Per-type index implementations (OpenAccountIndex, OpenChangeIndex,
  OpenGroupIndex, OpenProjectIndex) extend AbstractOpenIndex
- OpenIndexModule wires everything together via Guice, following the
  AbstractIndexModule pattern
- OpenConfiguration reads from the [opensearch] gerrit.config section
- Integration tests use Testcontainers with the official
  opensearchproject/opensearch Docker image

## Key divergences from index-elasticsearch:

- Mapping types (_type) removed from bulk request metadata, as
  OpenSearch does not support document type routing
- ChangeMapping simplified to a single index (open/closed change
  separation is handled at the query layer, not storage layer)
- OpenVersion enum covers OpenSearch major versions (V3+) rather
  than Elasticsearch versions
- Default admin username is 'admin' rather than 'elastic'
- regexp query builder uses flags: "ALL" rather than flags_value: 65535

## To be completed:

- SSL context wiring for production deployments with TLS enabled is
  not yet fully implemented. The configureHttpClientBuilder hook in
  OpenRestClientProvider is in place but currently a no-op.
- The OpenQueryAdapter abstraction is retained from the original but
  currently has only one implementation. It is a candidate for
  simplification in a follow-up change.
