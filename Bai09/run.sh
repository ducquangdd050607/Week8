ROOT_DIR=$(pwd)
SRC_DIR="$ROOT_DIR/src"
BUILD_DIR="$ROOT_DIR/build"
LIB_DIR="$ROOT_DIR/lib"
JUNIT_JAR="$LIB_DIR/junit-platform-console-standalone-6.0.3.jar"
mkdir -p "$BUILD_DIR"
javac -d "$BUILD_DIR" -cp "$JUNIT_JAR" "$SRC_DIR"/*.java
java -Dfile.encoding=UTF-8 -jar "$JUNIT_JAR" execute --class-path "$BUILD_DIR" --select-class GradeClassifierTest --details=tree --details-theme=ascii