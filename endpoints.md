# Customers

|   METHOD|   PATH|  DESCRIPTION |
|---|---|---|
| GET  | `/customers` | get all customers  |
| GET| `/search/{id}`| get customer by id  |
| GET  | `/search/name`| get customer by name  |
| POST     | `/customers`          | create new customer                      |
| PUT         | `/update/{id}`                       | update customer info                      |

# Example requests
Get all customers:
````
curl http://localhost:8081/customers
````
Get customer by customer id:
````
curl http://localhost:8081/customers/search/1
````
Get customer by name:
````
curl http://localhost:8081/customers/search/name?name=Anna+Svensson
````
Create new customer:
````
curl -X POST http://localhost:8081/customers \
-H "Content-Type: application/json" \
-d '{"name":"Test Customer","adress":"Testgatan 1, 111 22 Stockholm","email":"test@example.com"}'
````
Update customer info:
````
curl -X PUT http://localhost:8081/customers/update/1 \
-H "Content-Type: application/json" \
-d '{"name":"Anna Svensson", "adress":"Faktorsvägen 12, 967 51 Luleå", "email":"anna.svensson@example.com"}'
````

# Invoice

| METHOD  | PATH  | DESCRIPTION   |
|---|---|---|
| GET  | `/invoices`  | get all invoices  |
| GET  | `/search/{id}`   | get invoice by id  |
| GET     | `/search/customer/{customerId}`                | get invoices by customer id                   |
| GET         | `/search/status/{status}`                           | get invoices by status                                      |
| POST     | `/invoices`                 | create new customer                   |
| PUT         | `/update/{id}`                           | update invoice info                                      |
| PUT            | `/update-status/{id}`                                          | update invoice status only                                                        |

# Example requests
Get all invoices: 
````
curl http://localhost:8082/invoices
````
Get invoice by invoice id:
````
curl http://localhost:8082/invoices/search/1
````
Get invoices by customer id:
````
curl http://localhost:8082/invoices/search/customer/1
````
Create new invoice:
````
curl -X POST http://localhost:8082/invoices \
  -H "Content-Type: application/json" \
  -d '{"customerId":1,"charge":100,"status":"PAID","invoiceDate":"2026-12-04"}'
````
Get invoices by status:
````
curl http://localhost:8082/invoices/search/status/OVERDUE
````
Update invoice details:
````
curl -X PUT http://localhost:8082/invoices/update/3 \
-H "Content-Type: application/json" \
-d '{"charge":2000}'
````
Update invoice status only:
````
curl -X PUT http://localhost:8082/invoices/update-status/3?status=PAID
````
