#!/bin/bash
# Script de prueba para la API de autenticación
# Uso: bash test-auth.sh

set -e

# Configuración
API_URL="http://localhost:8080/api"
USERNAME="admin"
PASSWORD="1234"

# Colores para output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${YELLOW}🧪 Iniciando pruebas de autenticación...${NC}\n"

# 1. Test Login
echo -e "${YELLOW}1️⃣  Prueba: Login${NC}"
echo "POST $API_URL/auth/login"

LOGIN_RESPONSE=$(curl -s -X POST "$API_URL/auth/login" \
  -H "Content-Type: application/json" \
  -d "{
    \"username\": \"$USERNAME\",
    \"password\": \"$PASSWORD\"
  }")

echo -e "${GREEN}Response:${NC}"
echo "$LOGIN_RESPONSE" | jq .

# Extraer token
TOKEN=$(echo "$LOGIN_RESPONSE" | jq -r '.token')

if [ -z "$TOKEN" ] || [ "$TOKEN" == "null" ]; then
  echo -e "${RED}❌ No se obtuvo token. Abortando...${NC}"
  exit 1
fi

echo -e "${GREEN}✅ Token obtenido: ${TOKEN:0:50}...${NC}\n"

# 2. Test Clientes (Acceso protegido)
echo -e "${YELLOW}2️⃣  Prueba: GET /api/clientes (Protegido)${NC}"
echo "GET $API_URL/clientes"
echo "Authorization: Bearer $TOKEN"

CLIENTES_RESPONSE=$(curl -s -X GET "$API_URL/clientes" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json")

echo -e "${GREEN}Response:${NC}"
echo "$CLIENTES_RESPONSE" | jq .

# 3. Test sin token (debe fallar)
echo -e "\n${YELLOW}3️⃣  Prueba: GET /api/clientes (Sin token - debe fallar)${NC}"
echo "GET $API_URL/clientes"

NO_TOKEN_RESPONSE=$(curl -s -X GET "$API_URL/clientes" \
  -H "Content-Type: application/json")

echo -e "${YELLOW}Response (esperado sin acceso):${NC}"
echo "$NO_TOKEN_RESPONSE" | jq .

# 4. Test login con credenciales incorrectas
echo -e "\n${YELLOW}4️⃣  Prueba: Login con credenciales incorrectas (debe fallar)${NC}"
echo "POST $API_URL/auth/login"

INVALID_LOGIN=$(curl -s -X POST "$API_URL/auth/login" \
  -H "Content-Type: application/json" \
  -d "{
    \"username\": \"admin\",
    \"password\": \"incorrecta\"
  }")

echo -e "${YELLOW}Response (esperado error):${NC}"
echo "$INVALID_LOGIN" | jq .

echo -e "\n${GREEN}✅ Pruebas completadas${NC}"
