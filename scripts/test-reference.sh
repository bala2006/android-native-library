#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
base=library/android-native-library/modules
kotlinc "$base/geometry/Geometry.kt" "$base/motion/Motion.kt" "$base/rig/Rig.kt" "$base/onboarding/Flow.kt" "$base/character/Character.kt" "$base/adaptive-layout/AdaptiveLayout.kt" "$base/color/ColorMath.kt" "$base/ik/Ik.kt" "$base/particles/Particles.kt" "$base/backend/Backend.kt" tests/ReferenceTest.kt tests/AdvancedTest.kt -include-runtime -d "$tmp/test.jar"
java -jar "$tmp/test.jar"
g++ -std=c++17 -Wall -Wextra -Werror tests/native_test.cpp -o "$tmp/native-test"
"$tmp/native-test"
echo "Native reference checks passed"
