// Copyright (C) 2026 The Android Open Source Project
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.gerrit.opensearch;

import static com.google.common.truth.Truth.assertThat;
import static com.google.gerrit.testing.GerritJUnit.assertThrows;

import com.google.gerrit.exceptions.StorageException;
import com.google.gerrit.server.index.account.AccountIndexDefinition;
import com.google.gerrit.server.query.account.AbstractQueryAccountsTest;
import com.google.gerrit.testing.ConfigSuite;
import com.google.inject.Inject;
import com.google.inject.Injector;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.eclipse.jgit.lib.Config;
import org.junit.AfterClass;
import org.junit.Test;

public abstract class OpenAbstractQueryAccountsTest extends AbstractQueryAccountsTest {
  @ConfigSuite.Default
  public static Config defaultConfig() {
    return OpenTestUtils.createConfig();
  }

  @ConfigSuite.Config
  public static Config searchAfterPaginationType() {
    Config config = defaultConfig();
    config.setString("index", null, "paginationType", "SEARCH_AFTER");
    return config;
  }

  private static OpenContainer container;
  private static CloseableHttpClient client;

  protected static void startIndexService(OpenSearchVersion openVersion) {
    container = OpenContainer.createAndStart(openVersion);
    client = OpenTestUtils.createHttpClient(container);
  }

  @AfterClass
  public static void stopOpenSearchServer() {
    if (container != null) {
      container.stop();
    }
  }

  @Inject private AccountIndexDefinition accountIndexDefinition;

  @Override
  protected void initAfterLifecycleStart() throws Exception {
    super.initAfterLifecycleStart();
    OpenTestUtils.createAllIndexes(injector);
  }

  @Override
  protected Injector createInjector() {
    return OpenTestUtils.createInjector(config, testName, container);
  }

  @Test
  public void testErrorResponseFromAccountIndex() throws Exception {
    gApi.accounts().self().index();

    OpenTestUtils.closeIndex(client, container, testName);
    StorageException thrown =
        assertThrows(StorageException.class, () -> gApi.accounts().self().index());
    assertThat(thrown).hasMessageThat().contains("Failed to replace account");
  }

  @Test
  public void testNumDocs() throws Exception {
    assertThat(accountIndexDefinition.getIndexCollection().getSearchIndex().numDocs())
        .isGreaterThan(-1);
  }
}
