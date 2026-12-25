github_repository := "pcal43/mc-costumes-re"

clean:
    ./gradlew clean

compile:
    ./gradlew compileJava

jar:
    ./gradlew jar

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
    ./gradlew -q dependencies --configuration runtimeClasspath

clearCaches:
    ./gradlew --stop
    gradle_dir="${GRADLE_USER_HOME:-$HOME/.gradle}"; rm -rf -- "$gradle_dir/caches" "$gradle_dir/wrapper/dists" "$gradle_dir/daemon" "$gradle_dir/native"

chmod:
    chmod +x gradlew

run-forge:
    ./gradlew runClient

run-forge-server:
    ./gradlew runServer
