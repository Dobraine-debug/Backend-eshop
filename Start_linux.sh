#!/bin/bash

cd Backend/Warehouse
docker build -t warehouse-app .
docker compose up --build -d
cd ..
cd ..
cd Backend/ordersystem
docker build -t ordersystem-app .
docker compose up --build -d
cd ..
cd ..
cd customers
docker build -t customers-app .
docker compose up --build -d
cd ..
cd employee
docker build -t employee-app .
docker compose up --build -d
cd ..
cd invoice
cd ..
docker build -t invoice-app .
docker compose up --build -d
cd Frontend/store
java -jar store.jar