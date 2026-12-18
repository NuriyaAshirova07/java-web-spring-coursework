<!-- Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026 -->
# Library Manager — lab answers

## 2.3 — Why @Valid matters

In the experiment, removing @Valid from the REST create parameter allowed the invalid request to reach the service. The service saved it and returned HTTP 200. The DTO annotations still existed, but Spring MVC did not invoke validation for that parameter. Restoring @Valid returned HTTP 400 with field errors. This experiment was run on a temporary copy; the submitted controller keeps @Valid.

## 4.2 — JWT payload

The supplied token's decoded payload is `{"sub":"anna","role":"USER"}`. The subject is anna and the role is USER. Decoding alone does not verify the signature. The sample has no exp claim.

## 4.3 — Spring Security questions

1. Authentication establishes who someone is. Authorization decides what they may do. A library reader signs in with a password, then only a librarian may delete a book.
2. A 401 response means valid authentication is missing. A 403 response means an authenticated user lacks permission for the requested action.
3. The filter chain processes a request before the controller. Security filters can establish the identity and reject requests before application code runs.
4. A password hash lets the server verify a password without storing the original. A slow, salted password hash reduces the damage if the database is leaked.
5. A JWT has a header, payload and signature. The signature detects changes to the signed content when verified with the expected key and algorithm.
6. A short expiration limits the time a stolen token can be used. A refresh token can obtain a new access token after the old one expires and must be protected separately.
7. JWT payloads are generally encoded and readable. A password placed there could be exposed to anyone who obtains the token.

## 4.1 — Security observation

A temporary copy with Spring Security enabled displayed the default sign-in page. An unauthenticated GET to /api/books returned 401, and an authenticated request returned 200. The generated password was redacted from the evidence. Security was removed from the submitted application as requested in task 4.4.

## Guide self-check

- Returning entities can expose internal fields and couple the API to database changes. DTOs define the public data contract.
- @NotNull rejects null. @NotBlank also rejects empty and whitespace-only strings.
- Without @Valid on the request parameter, the normal MVC request-body validation is not triggered.
- A global exception handler gives clients consistent error responses.
- The sign-in and librarian examples above illustrate authentication and authorization.
- A missing identity produces 401; insufficient permissions produce 403.
- JWT payloads are readable. Signature verification detects tampering.
- Short token lifetimes limit exposure if a token is stolen.