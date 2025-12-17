# Address API Spec

## Create Address

Endpoint : POST /api/contacts/{idContact}/addresses

Request Header :
- X-API-TOKEN : Token (mandatory)

Request Body :
```json
{
  "street": "Jalan apa",
  "city": "Kota",
  "province": "provinsi",
  "country": "negara",
  "postalCode": "123123"
}
```
Response Body (Success) :

```json
{
  "data": {
    "id": "random-string",
    "street": "Jalan apa",
    "city": "Kota",
    "province": "provinsi",
    "country": "Negara",
    "postalCode": "123123"
  }
}
```
Response Body (Failed) :
```json
{
  "errors": "Contact is not found"
}
```
## Update Address

Endpoint : PUT /api/contacts/{idContact}/addresses/{idAddress}

Request Header :
- X-API-TOKEN : Token (mandatory)

Request Body :
```json
{
  "street": "Jalan apa",
  "city": "Kota",
  "province": "provinsi",
  "country": "negara",
  "postalCode": "123123"
}
```
Response Body (Success) :
```json
{
  "data": {
    "id": "random-string",
    "street": "Jalan apa",
    "city": "Kota",
    "province": "provinsi",
    "country": "Negara",
    "postalCode": "123123"
  }
}
```
Response Body (Failed) :
```json
{
  "errors": "Address is not found"
}
```
## Get Address

Endpoint : GET /api/contacts/{idContact}/addresses/{idAddress}

Request Header :
- X-API-TOKEN : Token (mandatory)

Response Body (Success) :
```json
{
  "data": {
    "id": "random-string",
    "street": "Jalan apa",
    "city": "Kota",
    "province": "provinsi",
    "country": "Negara",
    "postalCode": "123123"
  }
}
```
Response Body (Failed) :
```json
{
  "errors": "Address is not found"
}
```
## Remove Address

Endpoint : DELETE /api/contacts/{idContact}/addresses/{idAddress}

Request Header :
- X-API-TOKEN : Token (mandatory)

Response Body (Success) :
```json
{
  "data": "OK"
}
```
Response Body (Failed) :
```json
{
  "errors": "Address is not found"
}
```
## List Address

Endpoint : GET /api/contacts/{idContact}/addresses

Request Header :
- X-API-TOKEN : Token (mandatory)

Response Body (Success) :
```json
{
  "data": [
        {
          "id": "random-string",
        "street": "Jalan apa",
        "city": "Kota",
        "province": "provinsi",
        "country": "Negara",
        "postalCode": "123123"
      }
  ]
}
```
Response Body (Failed) :
```json
{
  "errors": "Address is not found"
}
```