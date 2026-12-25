github_repository := "pcal43/mc-costumes-re"

clean:
    ./gradlew clean

compile:
    ./gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava

compile-common:
    ./gradlew :common:compileJava

jar:
    ./gradlew :fabric:jar :neoforge:jar

release-jars:
    ./gradlew buildReleaseJars

release:
    ./gradlew release

ide:
    ./gradlew cleanIdea idea

pr:
    gh pr view "$(git branch --show-current)" --repo {{github_repository}} --web 2>/dev/null || gh pr create --repo {{github_repository}} --web

prs:
    {{ if os() == "macos" { "open" } else { "xdg-open" } }} https://github.com/{{github_repository}}/pulls

deps:
    ./gradlew -q :fabric:dependencies :neoforge:dependencies --configuration runtimeClasspath

clearCaches:
    ./gradlew --stop
    gradle_dir="${GRADLE_USER_HOME:-$HOME/.gradle}"; rm -rf -- "$gradle_dir/caches" "$gradle_dir/wrapper/dists" "$gradle_dir/daemon" "$gradle_dir/native"

chmod:
    chmod +x gradlew

run-fabric:
    ./gradlew :fabric:runClient

run-fabric-server:
    ./gradlew :fabric:runServer

run-neoforge:
    ./gradlew :neoforge:runClient

run-neoforge-server:
    ./gradlew :neoforge:runServer
