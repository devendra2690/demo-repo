FROM docker.elastic.co/beats/filebeat:8.15.0

# overwrite config
COPY filebeat.yaml /usr/share/filebeat/filebeat.yml

# necessary for ECS
USER root

# disable permission checks since ECS volumes are shared
ENTRYPOINT ["/usr/share/filebeat/filebeat", "--strict.perms=false", "-e", "-c", "/usr/share/filebeat/filebeat.yml"]
