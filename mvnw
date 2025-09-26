#!/bin/sh
# Simple wrapper that prefers Maven Wrapper, otherwise falls back to mvn on PATH
if [ -f "$(dirname "$0")/.mvn/wrapper/maven-wrapper.jar" ]; then
  exec sh "$(dirname "$0")/.mvn/wrapper/mvnw" "$@"
else
  exec mvn "$@"
fi
