# Frameworkium Lite

![CI](https://github.com/ham1/frameworkium-lite/actions/workflows/ci.yaml/badge.svg)

> [!IMPORTANT]
> **This project is no longer maintained.** 5.0.0 is the final release: there
> will be no more fixes, dependency upgrades or security updates.

A Framework for writing maintainable Selenium and REST API tests in Java.

Requires Java 25. 4.12.0 is the last release which works with Java 21.

It depends on `assertj-core` 4.0.0-M1, which is affected by
[CVE-2026-24400](https://github.com/advisories/GHSA-rqfh-9r24-8c9r). Do not use
its `isXmlEqualTo` assertions on XML you do not trust.

To use this you will need the following in your `pom.xml`

```xml
  <repositories>
    <!-- Enables us to fetch dependencies from github -->
    <repository>
      <id>jitpack.io</id>
      <url>https://jitpack.io</url>
    </repository>
  </repositories>

  <dependencies>
    <dependency>
      <groupId>com.github.ham1</groupId>
      <artifactId>frameworkium-lite</artifactId>
      <version>4.12.0</version>
    </dependency>
  </dependencies>
```

## Configuration

Set options as Java system properties:

```bash
mvn verify -Dbrowser=firefox -Dheadless=true
```

or put them in a Java properties file on the classpath and name it with `-Dconfig`:

```properties
# src/test/resources/grid.properties, used with -Dconfig=grid.properties
browser: firefox
gridURL: http://localhost:4444/
headless: true
```

A system property overrides the same option in the file. Options which are
on or off are only on when set to `true`.

### Browser

| Option | Default | Description |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox`, `edge`, `ie` or `safari` |
| `headless` | `false` | Run without a window. Chrome and Firefox only |
| `maximise` | `false` | Maximise the browser window |
| `gridURL` | | Run the browser on the Selenium Grid at this URL |
| `browserVersion` | | Browser version to request from the grid |
| `customBrowserImpl` | | Fully qualified name of a class implementing `Driver`, used instead of `browser`. With `gridURL`, only its capabilities are used |
| `remotewebdriver.tracing` | `false` | Enable Selenium's tracing of grid sessions |

### Running tests

| Option | Default | Description |
|---|---|---|
| `reuseBrowser` | `false` | Keep a pool of browsers for the whole suite instead of starting one per test |
| `threads` | `1` | Size of that pool. Set your test runner's thread count to match |
| `screenshotDirectory` | `screenshots` | Where to save screenshots of failed and skipped tests when Capture is not in use. System property only |

### Capture

Screenshots are sent to a Capture server when the first three options are all set.

| Option | Default | Description |
|---|---|---|
| `captureURL` | | URL of the Capture server |
| `sutName` | | Name of the system under test |
| `sutVersion` | | Version of the system under test |
| `capture.threads` | `4` | Number of threads sending screenshots |

## Running this project's tests

```bash
mvn verify                                      # unit and integration tests, using local Chrome
mvn verify -Dbrowser=firefox -Dheadless=true
```

The integration tests use pages and an API served from the test code, so they
need no third party sites. When the browser is on another machine, such as a
grid, set `-Dsite.host` to an address where it can reach the machine running
the tests.

Forked from https://github.com/Frameworkium/frameworkium-core

Incorporates a forked and updated version of
https://github.com/yandex-qatools/htmlelements
