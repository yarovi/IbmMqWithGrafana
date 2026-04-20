docker compose up rabbitmq

docker compose up rabbitmq-exporter

docker compose up prometheus

docker compose up grafana

http://host.docker.internal:9090

rabbitmq_queue_consumers{queue="greetings-queue"}