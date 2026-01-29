FROM gradle:8.5-jdk17 AS runner

WORKDIR /app

COPY build.gradle.kts settings.gradle.kts ./

RUN gradle dependencies --no-daemon

COPY src ./src

CMD ["gradle", "test", "--tests", "*ScenarioRunner", "--info", "--no-daemon"]