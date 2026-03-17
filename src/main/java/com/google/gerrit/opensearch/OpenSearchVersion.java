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

import com.google.common.base.Joiner;
import java.util.regex.Pattern;

public enum OpenSearchVersion {
  V3("3\\.\\d+\\.\\d+.*"),
  V4("4\\.\\d+\\.\\d+.*");

  private final String version;
  private final Pattern pattern;

  OpenSearchVersion(String version) {
    this.version = version;
    this.pattern = Pattern.compile(version);
  }

  public static class UnsupportedVersion extends OpenException {
    private static final long serialVersionUID = 1L;

    UnsupportedVersion(String version) {
      super(
          String.format(
              "Unsupported version: [%s]. Supported versions: %s", version, supportedVersions()));
    }
  }

  /**
   * Convert a version String to an OpenSearchVersion if supported.
   *
   * @param version for which to return an OpenSearchVersion
   * @return the corresponding OpenSearchVersion if supported
   */
  public static OpenSearchVersion forVersion(String version) {
    for (OpenSearchVersion value : OpenSearchVersion.values()) {
      if (value.pattern.matcher(version).matches()) {
        return value;
      }
    }
    throw new UnsupportedVersion(version);
  }

  public static String supportedVersions() {
    return Joiner.on(", ").join(OpenSearchVersion.values());
  }

  @Override
  public String toString() {
    return version;
  }
}
