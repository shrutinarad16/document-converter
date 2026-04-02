# Document Converter Service (Base64 ↔ Stream)

A production-ready Spring Boot REST API that allows users to upload files, convert them into Base64, transform them back into byte streams, and store them securely within the project directory — all with robust logging and clean architecture.

---

## Key Highlights

✔ Convert file → Base64 → Byte Stream
✔ Save processed files inside project (`/downloads`)
✔ Centralized logging inside `/logs` directory
✔ Clean layered architecture (Controller → Service → Utility)
✔ Unique file handling using UUID (no overwrite issues)
✔ Production-ready coding standards
✔ Optimized memory usage using streams

---

## Project Structure

```
document-converter/
│
├── logs/                  # Application logs
├── downloads/             # Processed files saved here
│
├── src/main/java/com/example/documentconverter/
│   ├── controller/        # REST Controllers
│   ├── service/           # Business Logic
│   ├── util/              # Utility Classes
│   ├── model/             # Response Models
│   └── DocumentConverterApplication.java
│
├── src/main/resources/
│   ├── application.properties
│   └── logback-spring.xml
│
└── pom.xml
```

---

## Tech Stack

* Java 17
* Spring Boot 3.x
* Maven
* REST APIs
* Logback (Logging)
* Multipart File Handling

---

## API Workflow

```
Client → Upload File → Convert to Base64 → Decode → Stream → Save → Response
```

---

## API Endpoint

### Upload & Convert File

**POST** `/api/document/convert`

### Request:

* Content-Type: `multipart/form-data`
* Key: `file` (type: file)

### Response:

```json
{
  "status": "SUCCESS",
  "message": "D:\\...\\downloads\\UUID_filename.txt"
}
```

---

## Output Directories

| Directory    | Purpose                 |
| ------------ | ----------------------- |
| `/downloads` | Stores processed files  |
| `/logs`      | Stores application logs |

---

## Core Concepts Used

### Base64 Encoding

* Converts binary data into text format
* Useful for API transmission and storage

### Byte Stream Processing

* Efficient handling of large files
* Prevents memory overflow

### UUID-Based File Naming

* Ensures unique file storage
* Prevents overwriting existing files

---

## Sample Logs

```
Processing file: abcd.txt
Base64 Length: 2048
Base64 Preview: SGVsbG8gd29ybGQgdGhpcyBpcyBhIHRlc3Q=
Decoded Byte Size: 1536
File saved at: D:\...\downloads\UUID_abcd.txt
```

---
## Curl 
```
curl --location 'http://localhost:4040/document/convert' \
--header 'Content-Type: application/json' \
--form 'file=@"/C:/Users/shruti.narad/Downloads/abcd.txt"'
```


## How to Run

### 1. Clone Repository

```
git clone https://github.com/shrutinarad16/document-converter.git
```

### 2. Navigate to Project

```
cd document-converter
```

### 3. Build Project

```
mvn clean install
```

### 4. Run Application

```
mvn spring-boot:run
```

---

## Testing (Postman)

* Method: **POST**
* URL: `http://localhost:4040/api/document/convert`
* Body: `form-data`

  * Key: `file`
  * Type: File

---

## Future Enhancements

* File Download API (Stream back to client)
* Store Base64 in Database
* JWT Authentication & Security
* Swagger API Documentation
* Cloud Storage Integration (AWS S3 / Azure Blob)
* Async Processing for large files

---

## Why This Project Stands Out

* Demonstrates real-world backend engineering skills
* Covers file handling, encoding, streaming & logging
* Follows clean architecture principles
* Production-ready and scalable design

---

## Author

**Shruti Narad**
Software Enginner | Java | Spring Boot | REST APIs

---

## If you like this project

Give it a ⭐ on GitHub — it helps recruiters notice it!

---
