FROM nginx:1.21-alpine

#openssl é uma dependência do dockerize
RUN apk add --no-cache openssl

ENV DOCKERIZE_VERSION v0.6.1

#Dockerize para imagens alpine, vai ser usado para garantir vai subir apenas quando as dependências estiverem prontas
RUN wget https://github.com/jwilder/dockerize/releases/download/$DOCKERIZE_VERSION/dockerize-linux-amd64-$DOCKERIZE_VERSION.tar.gz \
    && tar -C /usr/local/bin -xzvf dockerize-linux-amd64-$DOCKERIZE_VERSION.tar.gz \
    && rm dockerize-linux-amd64-$DOCKERIZE_VERSION.tar.gz

COPY default.conf /etc/nginx/conf.d/default.conf