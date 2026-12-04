# Test endpoints

## Purchase order - what we have purchased from our suppliers

### Create a new purchase order
POST /purchase-orders?supplierId=1

### Get all purchase orders
GET /purchase-orders

### Get a purchase order by id
GET /purchase-orders/{id}

### Get purchase orders by supplier id
GET /purchase-orders?supplierId=1

### Get purchase orders by date
GET /purchase-orders?date=2026-11-11

### Update status for a purchase order
PUT /purchase-orders/{id}/status?status=SHIPPED

## Purchase order line

### Create a new purchase order line (connects the line to the given order)
POST /purchase-order-lines?purchaseOrderId=1&articleId=1&quantity=1

### Get a purchase order line by id
GET /purchase-order-lines/{id}

### Get all purchased articles and their total quantities
GET /purchase-order-lines/quantities

### Get the total purchased quantity for a specific article
GET /purchase-order-lines/quantities/{articleId}

## Sales order - What we have sold to our customers

### Create a new sales order
POST /sales-orders?customerId=1

### Get all sales orders
GET /sales-orders

### Get a sales order by id
GET /sales-orders/{id}

### Get sales orders by customer id
GET /sales-orders?customerId=1

### Get sales orders by date
GET /sales-orders?date=2026-12-03

### Update sales order status
PUT /sales-orders/{id}/status?status=SHIPPED

## Sales order line

### Create a sales order line (connects the line to the given order)
POST /sales-order-lines?salesOrderId=1&articleId=1&quantity=1

### Get a sales order line by id
GET /sales-order-lines/{id}

### Get all purchased articles and their total quantities
GET /sales-order-lines/quantities

### Get the total purchased quantity for a specific article
GET /sales-order-lines/quantities/{articleId}

## Supplier

### Create a new supplier
POST /suppliers?name=bosse&phone=0313224444&email=bosse@example.com&address=storgatan

### Get all suppliers
GET /suppliers

### Get a supplier by id
GET /suppliers/{id}

### Get a supplier by name
GET /suppliers?name=Bosse