#!/bin/bash

JAR_FILE=target/ShellScript1-0.0.1-SNAPSHOT.jar
PROCESS_DATE=$1

if [ -z "$PROCESS_DATE" ]; then
    echo "Usage: ./run-batch.sh YYYY-MM-DD"
    exit 1
fi

if [ ! -f "$JAR_FILE" ]; then
    echo "Jar file not found. Run: mvn clean package"
    exit 1
fi

echo "Starting Spring Batch Job for date: $PROCESS_DATE"

java -jar $JAR_FILE \
  --spring.main.web-application-type=none \
  --spring.batch.job.name=employeeJob \
  processDate=$PROCESS_DATE \
  run.id=$(date +%s)

echo "Spring Batch Job Finished"