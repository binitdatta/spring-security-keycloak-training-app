#!/bin/bash

PROJECT_ROOT="/Users/binitdatta/Development/SpringSecurityTraining/spring-security-keycloak-training-app"

CONTROLLER="$PROJECT_ROOT/src/main/java/com/example/securitytraining/web/CrossFunctionalKnowledgeController.java"
TEMPLATE_DIR="$PROJECT_ROOT/src/main/resources/templates/cross-functional"
CSS_MAIN="$PROJECT_ROOT/src/main/resources/static/css/cross-functional-executive.css"
CSS_NAV="$PROJECT_ROOT/src/main/resources/static/css/cross-functional-navbar.css"
NAVBAR="$PROJECT_ROOT/src/main/resources/templates/fragments/navbar.html"

PASS=0
FAIL=0

check_file() {
    FILE="$1"

    if [ -f "$FILE" ]; then
        echo "PASS  $FILE"
        PASS=$((PASS + 1))
    else
        echo "FAIL  $FILE"
        FAIL=$((FAIL + 1))
    fi
}

echo
echo "============================================================"
echo " EXECUTIVE CROSS-FUNCTIONAL KNOWLEDGE VERIFICATION"
echo "============================================================"
echo

echo "CORE FILES"
echo "------------------------------------------------------------"

check_file "$CONTROLLER"
check_file "$CSS_MAIN"
check_file "$CSS_NAV"
check_file "$NAVBAR"
check_file "$TEMPLATE_DIR/index.html"

echo
echo "HTML PAGE COUNT"
echo "------------------------------------------------------------"

if [ -d "$TEMPLATE_DIR" ]; then

    HTML_COUNT=$(find "$TEMPLATE_DIR" -type f -name "*.html" | wc -l | tr -d ' ')

    echo "HTML pages found : $HTML_COUNT"
    echo "HTML pages expected: 67"

    if [ "$HTML_COUNT" -eq 67 ]; then
        echo "PASS  HTML page count is correct"
        PASS=$((PASS + 1))
    else
        echo "FAIL  Expected 67 HTML pages but found $HTML_COUNT"
        FAIL=$((FAIL + 1))
    fi

else

    echo "FAIL  Template directory does not exist:"
    echo "$TEMPLATE_DIR"

    FAIL=$((FAIL + 1))

fi

echo
echo "SPRING CONTROLLER ROUTE COUNT"
echo "------------------------------------------------------------"

if [ -f "$CONTROLLER" ]; then

    ROUTE_COUNT=$(grep -c '@GetMapping("/cross-functional' "$CONTROLLER")

    echo "Controller routes found : $ROUTE_COUNT"
    echo "Controller routes expected: 67"

    if [ "$ROUTE_COUNT" -eq 67 ]; then
        echo "PASS  Controller route count is correct"
        PASS=$((PASS + 1))
    else
        echo "FAIL  Expected 67 controller routes but found $ROUTE_COUNT"
        FAIL=$((FAIL + 1))
    fi

fi

echo
echo "VERIFY CONTROLLER ROUTES HAVE HTML PAGES"
echo "------------------------------------------------------------"

MISSING_TEMPLATE_COUNT=0

if [ -f "$CONTROLLER" ]; then

    grep 'return "cross-functional/' "$CONTROLLER" |
    sed -E 's/.*return "cross-functional\/([^"]+)".*/\1/' |
    while IFS= read -r TEMPLATE
    do
        FILE="$TEMPLATE_DIR/$TEMPLATE.html"

        if [ -f "$FILE" ]; then
            echo "PASS  $TEMPLATE.html"
        else
            echo "FAIL  Missing template for controller route: $TEMPLATE.html"
        fi
    done

fi

echo
echo "VERIFY EVERY HTML PAGE HAS A CONTROLLER MAPPING"
echo "------------------------------------------------------------"

if [ -f "$CONTROLLER" ] && [ -d "$TEMPLATE_DIR" ]; then

    find "$TEMPLATE_DIR" -type f -name "*.html" -print |
    sort |
    while IFS= read -r FILE
    do

        NAME=$(basename "$FILE" .html)

        if [ "$NAME" = "index" ]; then
            ROUTE="/cross-functional"
        else
            ROUTE="/cross-functional/$NAME"
        fi

        if grep -Fq "@GetMapping(\"$ROUTE\")" "$CONTROLLER"; then
            echo "PASS  $ROUTE"
        else
            echo "FAIL  No controller mapping for $ROUTE"
        fi

    done

fi

echo
echo "NAVBAR CROSS-FUNCTIONAL LINKS"
echo "------------------------------------------------------------"

if [ -f "$NAVBAR" ]; then

    NAV_COUNT=$(grep -o '/cross-functional[^}"]*' "$NAVBAR" |
                sort -u |
                wc -l |
                tr -d ' ')

    echo "Unique cross-functional navbar routes found: $NAV_COUNT"

    if grep -Fq 'id="crossFunctionalLeadershipDropdown"' "$NAVBAR";    if grep -Fq 'id="crossFunctionalLeadershipDropdown"' "$NAVBAists"
        PASS=$((PASS + 1))
    else
        echo "FAIL  Executive Cross-Functional dropdown ID not found"
        FAIL=$((FAIL + 1))
    fi

fi

echo
ecececCHECK FOR EMPTY HTML FILES"
echo "------------------------------------------------------------"

EMPTY_COUNT=0

if [ -d "$TEMPLATE_DIR" ]; then

    while IFS= read -r FILE
    do
        if [ ! -s "$FILE" ]; then
            echo "FAIL  Empty file: $FILE"
            EMPTY_COUNT=$((EMPTY_COUNT + 1))
        fi
    done < <(find "$TEMPLATE_DIR" -type f -name "*.html")

    if [ "$EMPTY_COUNT" -eq 0 ]; then
        echo "PASS  No empty HTML files"
        PASS=$((PASS + 1))
    else
        echo "FAIL  Empty HTML files found: $EMPTY_COUNT"
        FAIL=$((FAIL + EMPTY_COUNT))
    fi

fi

echo
echo "CHECK THYMELEAF NAVBAR INCLUDE"
echo "------------------------------------------------------------"

MISSING_NAV_INCLUDE=0

if [ -d "$TEMPLATE_DIR" ]; then

    while IFS= read -r FILE
    do
        if ! grep -Fq 'fragments/navbar :: navbar' "$FILE"; then
            echo "FAIL  Navbar fragment missing from:"
            echo "      $FILE"
            MISSING_NAV_INCLUDE=$((MISSING_NAV_INCLUDE + 1))
        fi
    done < <(find "$TEMPLATE_DIR" -type f -name "*.html")

    if [ "$MISSING_NAV_INCLUDE" -eq 0 ]; then
        echo "PASS  All HTML pages include the navbar fragment"
        PASS=$((PASS + 1))
    else
        echo "FAIL  Pages missing navbar: $MISSING_NAV_INCLUDE"
        FAIL=$((FAIL + MISSING_NAV_INCLUDE))
    fi

fi

echo
echo "============================================================"
echo " FINAL SUMMARY"
echo "============================================================"
echo
echo "PASS checks: $PASS"
echo "FAIL checks: $FAIL"
echo

if [ "$FAIL" -eq 0 ]; then
    echo "SUCCESS: Cross-Functional Knowledge installation looks correct."
else
    echo "WARNING: One or more verification checks failed."
    echo "Review only the lines beginning with FAIL."
fi

echo
echo "============================================================"
