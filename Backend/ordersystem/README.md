# Test endpoints

## Purchase order - what we have purchased from our suppliers

| METHOD | ENDPOINT                                    | DESCRIPTION                        |
|--------|---------------------------------------------|------------------------------------|
| POST   | /purchase-orders?employeeId=1&supplierId=1  | Create a new purchase order        |
| GET    | /purchase-orders                            | Get all purchase orders            |
| GET    | /purchase-orders/{id}                       | Get a purchase order by id         |
| GET    | /purchase-orders?employeeId=1               | Get purchase orders by employee id |
| GET    | /purchase-orders?supplierId=1               | Get purchase orders by supplier id |
| GET    | /purchase-orders?date=YYYY-MM-DD            | Get purchase orders by order date  |
| PUT    | /purchase-orders/{id}/status?status=SHIPPED | Update status for a purchase order |

## Purchase order line

| METHOD | ENDPOINT                                                       | DESCRIPTION                                             |
|--------|----------------------------------------------------------------|---------------------------------------------------------|
| POST   | /purchase-order-lines?purchaseOrderId=1&articleId=1&quantity=1 | Create a new purchase order line                        |
| GET    | /purchase-order-lines/{id}                                     | Get a purchase order line by id                         |
| GET    | /purchase-order-lines/quantities                               | Get all purchased articles and their total quantities   |
| GET    | /purchase-order-lines/quantities/{articleId}                   | Get the total purchased quantity for a specific article |

## Sales order - What we have sold to our customers

| METHOD | ENDPOINT                                 | DESCRIPTION                     |
|--------|------------------------------------------|---------------------------------|
| POST   | /sales-orders?customerId=1               | Create a new sales order        |
| GET    | /sales-orders                            | Get all sales orders            |
| GET    | /sales-orders/{id}                       | Get a sales order by id         |
| GET    | /sales-orders?customerId=1               | Get sales orders by customer id |
| GET    | /sales-orders?date=2026-12-03            | Get sales orders by order date  |
| PUT    | /sales-orders/{id}/status?status=SHIPPED | Update sales order status       |

## Sales order line

| METHOD | ENDPOINT                                                  | DESCRIPTION                                             |
|--------|-----------------------------------------------------------|---------------------------------------------------------|
| POST   | /sales-order-lines?salesOrderId=1&articleId=1&quantity=20 | Create a sales order line                               |
| GET    | /sales-order-lines/{id}                                   | Get a sales order line by id                            |
| GET    | /sales-order-lines/quantities                             | Get all sold articles and their total quantities        |
| GET    | /sales-order-lines/quantities/{articleId}                 | Get the total purchased quantity for a specific article |

## Supplier

| METHOD | ENDPOINT                                                                         | DESCRPTION             |
|--------|----------------------------------------------------------------------------------|------------------------|
| POST   | /suppliers?name=bosse&phone=0313224444&email=bosse@example.com&address=storgatan | Create a new supplier  |
| GET    | /suppliers                                                                       | Get all suppliers      |
| GET    | /suppliers/{id}                                                                  | Get a supplier by id   |
| GET    | /suppliers?name=Bosse                                                            | Get a supplier by name |