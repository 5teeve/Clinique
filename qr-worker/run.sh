#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

CDN_DIR="/usr/local/cdn"
if [[ ! -d "$CDN_DIR" || ! -w "$CDN_DIR" ]]; then
    echo "ERREUR : $CDN_DIR doit exister et etre accessible en ecriture." >&2
    exit 1
fi

exec ./mvnw spring-boot:run
