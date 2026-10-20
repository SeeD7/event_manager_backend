#!/bin/bash

ENTITY="User"
LOWER_ENTITY="user"

BASE_DIR="src/main/java/com/zeromus/eventmanager"

mkdir -p "$BASE_DIR/domain/model"
mkdir -p "$BASE_DIR/application/usecase/$LOWER_ENTITY"
mkdir -p "$BASE_DIR/application/service/$LOWER_ENTITY"
mkdir -p "$BASE_DIR/application/port/out"
mkdir -p "$BASE_DIR/infrastructure/inbound/rest"
mkdir -p "$BASE_DIR/infrastructure/outbound/persistence"

echo "Dossiers créés avec succès pour $ENTITY !"