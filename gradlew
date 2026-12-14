#!/usr/bin/env sh
# Lightweight bootstrapper for this POC. Uses Gradle 9.6.0, downloading it when needed.
set -eu

GRADLE_VERSION="9.6.0"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
GRADLE_DIR="$GRADLE_USER_HOME/manual-gradle/gradle-$GRADLE_VERSION"

if command -v gradle >/dev/null 2>&1; then
    INSTALLED_VERSION="$(gradle --version | sed -n 's/^Gradle //p' | head -n 1)"
    if [ "$INSTALLED_VERSION" = "$GRADLE_VERSION" ]; then
        exec gradle "$@"
    fi
fi

if [ ! -x "$GRADLE_DIR/bin/gradle" ]; then
    if ! command -v curl >/dev/null 2>&1 || ! command -v unzip >/dev/null 2>&1; then
        echo "Gradle $GRADLE_VERSION is required. Install it or provide curl and unzip to bootstrap it." >&2
        exit 1
    fi
    mkdir -p "$GRADLE_USER_HOME/manual-gradle"
    ZIP="$GRADLE_USER_HOME/manual-gradle/gradle-$GRADLE_VERSION-bin.zip"
    echo "Downloading Gradle $GRADLE_VERSION..."
    curl -fL "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -o "$ZIP"
    unzip -q -o "$ZIP" -d "$GRADLE_USER_HOME/manual-gradle"
fi

exec "$GRADLE_DIR/bin/gradle" "$@"
