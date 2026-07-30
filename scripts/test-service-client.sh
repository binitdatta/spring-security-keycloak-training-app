#!/usr/bin/env bash
set -euo pipefail

KEYCLOAK_BASE_URL="${KEYCLOAK_BASE_URL:-http://localhost:8081}"
REALM="${KEYCLOAK_REALM:-spring-security-training}"
CLIENT_ID="${KEYCLOAK_SERVICE_CLIENT_ID:-spring-security-training-service}"
CLIENT_SECRET="${KEYCLOAK_SERVICE_CLIENT_SECRET:-training-service-secret-change-me}"
API_BASE_URL="${APP_API_BASE_URL:-http://localhost:8080}"

TOKEN_RESPONSE=$(curl --fail --silent --show-error \
  -u "${CLIENT_ID}:${CLIENT_SECRET}" \
  -d grant_type=client_credentials \
  "${KEYCLOAK_BASE_URL}/realms/${REALM}/protocol/openid-connect/token")

ACCESS_TOKEN=$(python3 -c 'import json,sys; print(json.load(sys.stdin)["access_token"])' <<<"${TOKEN_RESPONSE}")

echo "Access token obtained. Calling ${API_BASE_URL}/api/customers ..."
curl --fail --silent --show-error \
  -H "Authorization: Bearer ${ACCESS_TOKEN}" \
  "${API_BASE_URL}/api/customers" | python3 -m json.tool
