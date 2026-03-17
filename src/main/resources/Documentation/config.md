# Configuration

## Section index

### index.maxLimit

Maximum limit to allow for search queries. Requesting results above this limit will truncate the
list (but will still set `_more_changes` on result lists). Set to 0 for no limit. This value
should not exceed the `index.max_result_window` value configured on the OpenSearch server. If a
value is not configured during site initialization, defaults to 10000, which is the default value
of `index.max_result_window` in OpenSearch.

### index.paginationType

The pagination type to use when index queries are repeated to obtain the next set of results.
Supported values are: `OFFSET` and `SEARCH_AFTER`. For more information, refer to
[`index.paginationType`](https://gerrit-review.googlesource.com/Documentation/config-gerrit.html#index.paginationType).

Defaults to `OFFSET`.
Note: paginationType `NONE` is not supported and Gerrit will not start if it is configured (results
in `ProvisionException`).

## Section opensearch

Note that when Gerrit is configured to use OpenSearch, the OpenSearch
server(s) must be reachable during the site initialization.

### opensearch.prefix

This setting can be used to prefix index names to allow multiple Gerrit instances in a single
OpenSearch cluster. Prefix `gerrit1_` would result in a change index named
`gerrit1_changes_0001`.

Not set by default.

### opensearch.server

OpenSearch server URI in the form `http[s]://hostname:port`. The `port` is optional and defaults
to `9200` if not specified.

At least one server must be specified. May be specified multiple times to configure multiple
OpenSearch servers.

Note that the site initialization program only allows to configure a single
server. To configure multiple servers the `gerrit.config` file must be edited
manually.

### opensearch.numberOfShards

Sets the number of shards to use per index. Refer to the
[OpenSearch documentation](https://opensearch.org/docs/latest/install-and-configure/configuring-opensearch/index-settings/) for details.

Defaults to 1.

### opensearch.numberOfReplicas

Sets the number of replicas to use per index. Refer to the
[OpenSearch documentation](https://opensearch.org/docs/latest/install-and-configure/configuring-opensearch/index-settings/) for details.

Defaults to 1.

### opensearch.maxResultWindow

Sets the maximum value of `from + size` for searches to use per index. Refer to the
[OpenSearch documentation](https://opensearch.org/docs/latest/install-and-configure/configuring-opensearch/index-settings/) for details.

Defaults to 10000.

### opensearch.connectTimeout

Sets the timeout for connecting to OpenSearch.

Defaults to `1 second`.

### opensearch.socketTimeout

Sets the timeout for the underlying connection. For more information, refer to
[`httpd.idleTimeout`](https://gerrit-documentation.storage.googleapis.com/Documentation/3.5.2/config-gerrit.html#httpd.idleTimeout).

Defaults to `30 seconds`.

## OpenSearch Security

When security is enabled in OpenSearch, the username and password must be provided. Note that
the same username and password are used for all servers.

OpenSearch enables the security plugin by default. For further information about OpenSearch
security, please refer to
[the documentation](https://opensearch.org/docs/latest/security/configuration/index/).

### opensearch.username

Username used to connect to OpenSearch.

If a password is set, defaults to `admin`, otherwise not set by default.

### opensearch.password

Password used to connect to OpenSearch.

Not set by default.

### opensearch.codec

Sets the codec to be used for the index data. For further information about supported codecs,
please refer to the static index setting
[index.codec](https://opensearch.org/docs/latest/install-and-configure/configuring-opensearch/index-settings/).

Defaults to `default`.

[Back to @PLUGIN@ documentation index][index]

[index]: index.html