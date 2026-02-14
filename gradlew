#!/bin/sh
APP_HOME="$(cd "$(dirname "$0")" && pwd -P)"
JAR="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"
[ ! -f "$JAR" ] && { command -v gradle >/dev/null && gradle wrapper --gradle-version 8.8 || { echo "No wrapper"; exit 1; }; }
exec "${JAVA_HOME:+$JAVA_HOME/bin/}java" -Xmx64m -Xms64m -classpath "$JAR" org.gradle.wrapper.GradleWrapperMain "$@"
