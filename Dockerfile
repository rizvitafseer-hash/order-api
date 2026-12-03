FROM ubuntu:24.04

RUN apt-get update \
 && apt-get install -y --no-install-recommends openjdk-21-jre-headless ca-certificates \
 && rm -rf /var/lib/apt/lists/* \
 && groupadd --gid 1001 quarkus \
 && useradd --uid 1001 --gid quarkus --no-create-home --shell /usr/sbin/nologin quarkus

WORKDIR /deployments

COPY --chown=quarkus:quarkus target/quarkus-app/lib/ ./lib/
COPY --chown=quarkus:quarkus target/quarkus-app/*.jar ./
COPY --chown=quarkus:quarkus target/quarkus-app/app/ ./app/
COPY --chown=quarkus:quarkus target/quarkus-app/quarkus/ ./quarkus/

EXPOSE 8080
USER quarkus

ENV JAVA_OPTS="-Dquarkus.http.host=0.0.0.0 \
-Djava.util.logging.manager=org.jboss.logmanager.LogManager"
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /deployments/quarkus-run.jar"]
