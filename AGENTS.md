# QA Automation Rules (Java + REST Assured + TestNG)
1. Follow existing RequestSpecification / POJO / DTO patterns—avoid hardcoding base URLs, tokens, or raw JSON inside test methods.
2. Always assert HTTP status codes AND key JSON response fields/schema (never rely on status code 200 alone).
3. Include negative and boundary API test cases (e.g., 400/401/404 responses, missing required fields, invalid payloads).
4. Never hardcode secrets, passwords, or API tokens in test files.
5. Write ONLY the exact number of tests requested, and never weaken assertions to make failing tests pass.