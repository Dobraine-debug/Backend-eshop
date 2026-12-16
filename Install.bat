cd Backend/Warehouse
docker build -t warehouse-app .
docker compose up --build -d
cd ..
cd ..
cd Frontend/Store
docker build -t store-app .
docker compose up --build -d