#!/bin/bash

ROOT="/Users/binitdatta/Development/SpringSecurityTraining/spring-security-keycloak-training-app"

CONTROLLER="$ROOT/src/main/java/com/example/securitytraining/web/CrossFunctionalKnowledgeController.java"
TEMPLATE_DIR="$ROOT/src/main/resources/templates/cross-functional"
NAVBAR="$ROOT/src/main/resources/templates/fragments/navbar.html"
CSS_MAIN="$ROOT/src/main/resources/static/css/cross-functional-executive.css"
CSS_NAV="$ROOT/src/main/resources/static/css/cross-functional-navbar.css"

FAIL=0

echo
echo "============================================================"
echo " CROSS-FUNCTIONAL KNOWLEDGE FINAL VERIFICATION"
echo "============================================================"
echo

echo "1. CORE FILES"
echo "------------------------------------------------------------"

for FILE in \
"$CONTROLLER" \
"$NAVBAR" \
"$CSS_MAIN" \
"$CSS_NAV" \
"$TEMPLATE_DIR/index.html"
do
    if [ -f "$FILE" ]; then
        echo "PASS  $FILE"
    else
        echo "FAIL  $FILE"
        FAIL=$((FAIL + 1))
    fi
done

echo
echo "2. HTML PAGE COUNT"
echo "------------------------------------------------------------"

HTML_COUNT=$(find "$TEMPLATE_DIR" -type f -name "*.html" | wc -l | tr -d ' ')

echo "Found   : $HTML_COUNT"
echo "Expected: 67"

if [ "$HTML_COUNT" -eq 67 ]; then
    echo "PASS  HTML count is correct"
else
    echo "FAIL  HTML count is incorrect"
    FAIL=$((FAIL + 1))
fi

echo
echo "3. CONTROLLER ROUTE COUNT"
echo "------------------------------------------------------------"

ROUTE_COUNT=$(grep -c '@GeROUTE_COUNT=$(grep -c '@GeROUTE_COUNT=$(grep -c '@GeROUTE_COU$ROUTE_COUNT"
echo "Expected: 67"

if [ "$ROUTE_COUNT" -eq 67 ]; then
    echo "PASS  Controller route count is correct"
else
    echo "FAIL  Controller route count is incorrect"
    FAIL=$((FAIL + 1))
fi

echo
echo "4. NAVBAR DROPDOWN"
echo "------------------------------------------------------------"

if grep -Fq 'id="crossFunctionalLeadershipDropdown"' "$NAVBAR"; then
    echo "PASS  Executive Cross-Functional dropdown exists"
else
    echo "FAIL  Executive Cross-Functional dropdown not found"
    FAIL=$((FAIL + 1))
fi

echo
echo "5. NAVBAR ROUTE COUNT"
echo "------------------------------------------------------------"

NAV_COUNT=$(grep -o '/cross-functional[^}"]*' "$NAVBAR" | sort -u | wc -l | tr -d ' ')

echo "Unique cross-functional navbar routes found: $NAV_COUNT"

if [ "$NAV_COUNT" -ge 67 ]; then
    echo "PASS  Navbar contains the expected cross-functional links"
else
    echo "WARNING  Navbar has fewer than 67 unique cross-functional routes"
fi

echo
echo "6. EMPTY HTML FILE CHECK"
echo "------------------------------------------------------------"

EMPTY_COUNT=0

for FILE in "$TEMPLATE_DIR"/*.html
do
    if [ ! -s "$FIL    if [ ! -s "$FIL    if [ ! -s "$FIL    if [ !"
        EMPTY_COUNT=$((EMPTY_COUNT + 1))
    fi
done

if [ "$EMPTY_COUNT" -eq 0 ]; then
    echo "PASS  No empty HTML files"
else
    FAIL=$((FAIL + EMPTY_COUNT))
fi

echo
echo "7. NAVBAR FRAGMENT ON ALL PAGES"
echo "------------------------------------------------------------"

MISSING_NAV=0

for FILE in "$TEMPLATE_DIR"/*.html
do
    if ! grep -Fq 'fragments/navbar :: navbar' "$FILE"; then
        echo "FAIL  Navbar fragment missing: $FILE"
        MISSING_NAV=$((MISSING_NAV + 1))
    fi
done

if [ "$MISSING_NAV" -eq 0 ]; then
    echo "PASS  All 67 pages include the navbar"
else
    FAIL=$((FAIL + MISSING_NAV))
fi

echo
echo "8. VERIFY IMPORTANT SAMPLE ROUTES"
echo "------------------------------------------------------------"

for PAGE in \
"executive-role" \
"finance-for-leaders" \
"capex-opex" \
"organizational-design" \
"customer-economics" \
"operations-management" \
"technology-strategy" \
"ai-strategy" \
"cybersecurity-for-executives" \
"contracts" \
"executive-communication"
do

    FILE="$TEMPLATE_DIR/$PAGE.html"

    if [ -f "$FILE" ]; then
        echo "PASS  /cross-functional/$PAGE"
    else
        echo "FAIL  /cross-functional/$PAGE"
        FAIL=$((FAIL + 1))
    fi

done

echo
echo "============================================================"
echo " FINAL RESULT"
echo "============================================================"
echo

if [ "$FAIL" -eq 0 ]; then
    echo "SUCCESS"
    echo "Cross-Functional Knowledge installation is complete."
else
    echo "FAILURES FOUND: $FAIL"
fi

echo
echo "============================================================"
