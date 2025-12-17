# USER API Spec

## Register User
Endpoint: POST /api/users
Request Body:
```json
{
  "username": "khannedy",
  "password": "rahasia",
  "name": "Eko Kurniawan Khannedy"
}
```
Response Body (Success):
```json
{
  "data": "OK"
}
```
Response Body (Failed):
```json
{
  "errors": "Username must not blank, ???"
}
```
## Login User
Endpoint: POST /api/auth/login
Request Body:
```json
{
  "username": "khannedy",
  "password": "rahasia"
}
```
Response Body (Success):
```json
{
  "data": {
    "token": "TOKEN",
    "expiredAt": 123123123 // millisecond
  }
}
```
Response Body (Failed, 401):
```json
{
  "errors": "Username or password wrong"
}
```
## Get User
Endpoint: GET /api/users/current
Request Header :
- X-API-TOKEN : Token (mandatory)
Response Body (Success):
```json
{
  "data": {
    "username": "khannedy",
    "name": "Eko Kurniawan Khannedy"
  }
}
```
Response Body (Failed, 401):
```json
{
  "errors": "Unauthorized"
}
```
## Update User
Endpoint: PUT /api/users/current
Request Header :
- X-API-TOKEN : Token (mandatory)
Request Body:
```json
{
  "name": "Eko Khannedy", // put if only want to update name
  "password": "new password" // put if only want to update password
}
```
Response Body (Success):
```json
{
  "data": {
    "username": "khannedy",
    "name": "Eko kurniawan khannedy"
  }
}
```
Response Body (Failed, 401):
```json
{
  "errors": "Username or password wrong"
}
```
## Logout User
Endpoint: DELETE /api/auth/logout
Request Header :
- X-API-TOKEN : Token (mandatory)
Response Body (Success):
```json
{
  "data": "OK"
}
```