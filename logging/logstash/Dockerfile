FROM docker.elastic.co/logstash/logstash:8.15.0

# Increase Java Heap Space for the plugin installation command
RUN export LS_JAVA_OPTS="-Xmx2g" && bin/logstash-plugin install logstash-output-opensearch

# Copy your pipeline
COPY logstash.conf /usr/share/logstash/pipeline/logstash.conf