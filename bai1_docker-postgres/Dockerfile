FROM postgres:15 AS base

FROM base AS stage1
COPY init.sql /docker-entrypoint-initdb.d/

FROM postgres:15
ENV POSTGRES_USER=admin
ENV POSTGRES_PASSWORD=123456
ENV POSTGRES_DB=mydb

COPY --from=stage1 /docker-entrypoint-initdb.d/ /docker-entrypoint-initdb.d/