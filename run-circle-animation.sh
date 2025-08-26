#!/bin/bash
# Run Circle Animation Application
# Navigate to project directory and run with Maven

cd "$(dirname "$0")"
echo "Starting Circle Animation Studio..."
echo "Features:"
echo "- Click Grow/Shrink buttons or use Up/Down arrow keys"
echo "- Double-click anywhere to toggle fade animation"
echo "- Circle radius is bounded between 10-100 pixels"
echo ""

mvn exec:java -Dexec.mainClass="com.circle.CircleAnimationApp"
