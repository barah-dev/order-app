# Automated Testing Pipeline

## Project Overview

This project uses Spring Boot, Java 25, and Maven.
Two testing levels were implemented:
- Unit Testing using JUnit 5 and Mockito.
- API Testing using Playwright.

UI Testing was not implemented, based on the instructor's approval to choose only two testing levels.
Defects Found and Fixed

The first defect was that the application allowed an order with quantity zero. The unit test "shouldRejectZeroQuantity" exposed this issue. I fixed it by changing the condition from "quantity < 0" to "quantity <= 0".

The second defect was that a 10% discount was applied when the subtotal was exactly 100. The unit test "shouldNotApplyDiscountWhenSubtotalIsExactly100" exposed this issue. I fixed it by changing the condition from "subtotal >= 100" to "subtotal > 100".
Test Execution Time

Unit tests and API tests were both executed successfully. UI tests were not selected for this project, based on the instructor's approval. Therefore, a comparison of execution times across all three testing levels was not performed.
Test Order

UI tests usually run last because they are slower and require a browser and a running application. Running unit tests first helps detect simple problems quickly. If UI tests ran first, the pipeline could take longer before reporting failures in unit or API tests.

UI tests were not included in this project because only two testing levels were selected with the instructor's approval.
Running Tests in CI

I configured GitHub Actions to run the tests automatically.

The pipeline uses Java 25 and Maven for unit tests, and Node.js with Playwright for API tests. The backend application is started before the API tests run. This allows the tests to run in the GitHub Actions environment, not only on my local machine.
Unexpected Test Failure

During API testing, the expected total was 100, but the application returned 90. The reason was that the backend server was still running an older version of the code. I stopped the old server and restarted the application. After that, the API tests passed successfully.
