# OffistrMobile FOSS CI image
#
# Pre-bakes the Android SDK platform/build-tools/NDK pins AND the Gradle
# wrapper + dependency cache, so every Actions job skips the multi-GB
# downloads that made each build ~9 min. Rebuilt weekly + on
# workflow_dispatch by .forgejo/workflows/ci-image.yaml, then consumed by
# build.yaml via `runs-on: docker://offistrmobile-ci:latest`.
#
# The image is built inside the persistent Docker-in-Docker store
# (see the forgejo-runner stack), so it survives runner restarts and is
# reused across jobs — no per-job pull.
#
# Version pins mirror app_manager/gradle/libs.versions.toml.
ARG ANDROID_BASE=cimg/android:2025.12.1-browsers
FROM ${ANDROID_BASE}

ARG COMPILE_SDK=36
ARG BUILD_TOOLS=36.0.0
ARG NDK_VERSION=28.2.13676358

USER root

# Install the exact SDK packages the app needs (idempotent: already-present
# packages are a no-op). Accept all licenses non-interactively.
RUN sdkmanager --update >/dev/null 2>&1 || true
RUN sdkmanager \
        "platforms;android-${COMPILE_SDK}" \
        "build-tools;${BUILD_TOOLS}" \
        "ndk;${NDK_VERSION}" >/dev/null 2>&1 || true
RUN yes | sdkmanager --licenses >/dev/null 2>&1 || true

USER circleci

# Warm the Gradle wrapper + dependency cache by resolving the app's real
# dependencies once at image build time. Kept small: :appmanager:dependencies
# populates ~/.gradle without compiling the whole app.
COPY --chown=circleci:circleci . /workspace
WORKDIR /workspace/app_manager
RUN chmod +x gradlew \
    && ./gradlew --no-daemon -PwithEditors=false :appmanager:dependencies >/dev/null 2>&1 || true

# The source is checked out fresh by each job; only the cache is worth keeping.
WORKDIR /workspace
RUN rm -rf /workspace/app_manager /workspace/toolkit /workspace/app_manager_from_libs /workspace/libsnapshot || true

# Drop a marker so a build can confirm it's running on the pre-baked image.
RUN echo "offistrmobile-ci" > /tmp/ci-image-marker && cat /tmp/ci-image-marker
