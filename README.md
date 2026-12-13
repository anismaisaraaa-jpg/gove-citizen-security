# GovE-Citizen Security Analysis

## 2. Security Analysis

This section discusses two security vulnerabilities identified in the GovE-Citizen platform:

1. **Flaw 2: Path Traversal in Document Download**
2. **Flaw 3: Blind SQL Injection in Citizen Status**

The analysis covers the vulnerability description, root cause, exploit scenario, security impact, and mitigation strategies.

---

## 2.1 Flaw 2: Path Traversal in Document Download

### 2.1.1 Vulnerability Description

Path Traversal is a security vulnerability that allows attackers to manipulate file paths and access files outside the authorised directory.

In the GovE-Citizen platform, the document download function does not properly validate user-provided file paths. This may allow unauthorised access to sensitive server files.

**Affected Endpoint**

| Attribute | Details |
|---|---|
| HTTP Method | `GET` |
| Endpoint | `/download/document` |
| Parameter | `path` |
| Vulnerability | Path Traversal |

### 2.1.2 Root Cause Analysis

The vulnerability is caused by the following issues:

- **Improper Input Validation:** User-provided file paths are not properly checked.
- **Lack of Path Canonicalization:** Actual file locations are not verified.
- **Unsafe File Access:** User input is directly combined with server directories.
- **Insufficient Access Control:** File permissions are not properly enforced.

### 2.1.3 Exploit Scenario

An attacker may modify the file path using directory traversal sequences such as `../` to access files outside the authorised directory.

**Example Attack:**

```http
GET /download/document?path=../../../../etc/shadow
```

If the application does not validate the resolved path, sensitive server files may be exposed.

### 2.1.4 Security Impact

The potential impacts include:

- **Sensitive Data Exposure:** Confidential server files may be accessed.
- **Privacy Violation:** Citizens' personal documents may be leaked.
- **Information Disclosure:** Server configuration details may be exposed.
- **Further Attacks:** Exposed information may help attackers.
- **Reputational Damage:** Loss of public trust.

### 2.1.5 Mitigation Strategies

The following security measures can help prevent Path Traversal:

- **Input Validation:** Validate filenames before processing.
- **Path Canonicalization:** Verify actual file locations.
- **Access Restriction:** Restrict access to authorised directories.
- **Access Control:** Allow only permitted document downloads.
- **Least Privilege:** Limit filesystem permissions.
- **Secure File IDs:** Use server-generated document IDs instead of arbitrary file paths.

---

## 2.2 Flaw 3: Blind SQL Injection in Citizen Status

### 2.2.1 Vulnerability Description

Blind SQL Injection occurs when attackers manipulate SQL queries through malicious input. Instead of displaying database results or errors, attackers observe application behaviour, such as response time, to obtain sensitive information.

In the GovE-Citizen platform, this vulnerability affects the citizen status verification function because user input is directly inserted into SQL queries without Prepared Statements.

**Affected Endpoint**

| Attribute | Details |
|---|---|
| HTTP Method | `POST` |
| Endpoint | `/verify/citizen-status` |
| Vulnerability | Blind SQL Injection |
| Course Topic | C4 – SQL Injection |
| Taxonomy | Input Validation |

### 2.2.2 Root Cause Analysis

The vulnerability is caused by the following issues:

- **Improper Input Handling:** User input is directly inserted into SQL queries.
- **Lack of Prepared Statements:** SQL commands and user input are not separated.
- **Insufficient Input Validation:** Citizen ID is not properly validated.
- **Dynamic SQL Construction:** SQL queries use unsafe string concatenation.
- **Suppressed Database Errors:** Hiding errors does not prevent SQL Injection.

### 2.2.3 Exploit Scenario

An attacker may submit specially crafted input through the POST request to manipulate database queries.

**Example Time-Based SQL Injection Payload:**

```sql
' AND SLEEP(5) --
```

If the application is vulnerable and supports the database syntax, the database may delay its response. Attackers can observe response times to infer sensitive citizen information.

**Attack Process:**

1. Attacker accesses the citizen status function.
2. Submits manipulated input.
3. Application builds an unsafe SQL query.
4. Database executes the injected expression.
5. Attacker observes response delays.
6. Sensitive information may be inferred.

### 2.2.4 Security Impact

The potential impacts include:

- **Sensitive Data Exposure:** Confidential citizen records may be accessed.
- **National ID Disclosure:** Personal identification details may be exposed.
- **Privacy Violation:** Unauthorised access to citizen information.
- **Database Compromise:** Stored data may be accessed or manipulated.
- **Reputational Damage:** Loss of public trust.

### 2.2.5 Mitigation Strategies

The following security measures can help prevent Blind SQL Injection:

- **Prepared Statements:** Use parameterized SQL queries.
- **Input Validation:** Validate citizen identification numbers.
- **Least Privilege:** Restrict database permissions.
- **Secure Error Handling:** Hide internal database errors.
- **Security Monitoring:** Detect unusual requests and response delays.
- **Security Testing:** Perform regular SQL Injection testing and SAST.

---

## 3. Conclusion

The Path Traversal and Blind SQL Injection vulnerabilities demonstrate the importance of secure input handling, proper access control, and secure database interactions.

Implementing appropriate security mechanisms can help protect the GovE-Citizen platform and prevent unauthorised access to sensitive citizen information.
