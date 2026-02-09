#!/bin/bash

# Build APK using Docker

echo "Building Android APK with Docker..."

# Build Docker image
docker build -t interval-timer-builder .

# Run container and build APK
docker run --rm -v $(pwd)/app/build/outputs:/app/app/build/outputs interval-timer-builder

echo "Build complete!"
echo "APK location: app/build/outputs/apk/debug/app-debug.apk"
