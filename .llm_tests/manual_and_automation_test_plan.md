### Test Plan for Migrated Java Project
#### Unit Test Inventory
* `AAuditTrail` class:
	+ Test constructor initialization of `auditorAware` object
	+ Assert `auditorAware` is not null
* `ABaseAuditTrail` class:
	+ Test `createdBy` field with valid and invalid input
	+ Assert `createdBy` field is set correctly
* `APIErrorBuilder` class:
	+ Test `notFound` method with valid input
	+ Test `conflict` method with valid input
	+ Assert returned `ResponseAPIErrorDTO` objects have correct values

#### Automated Test Plan
* Integration tests:
	+ Test API endpoints for correct response codes and data
	+ Use tools like Postman or REST Assured for API testing
* API checks:
	+ Test API error handling for different scenarios (e.g. not found, conflict, internal server error)
	+ Use tools like WireMock or MockServer for API mocking
* Regression suite:
	+ Run automated tests for entire application to ensure no regressions

#### Manual Test Cases
1. User flow: Create a new audit trail
	* Steps:
		1. Log in to the application
		2. Navigate to the audit trail creation page
		3. Fill in required fields
		4. Submit the form
	* Expected results:
		+ Audit trail is created successfully
		+ Created by field is set correctly
2. User flow: Update an existing audit trail
	* Steps:
		1. Log in to the application
		2. Navigate to the audit trail update page
		3. Update required fields
		4. Submit the form
	* Expected results:
		+ Audit trail is updated successfully
		+ Updated by field is set correctly
3. User flow: Delete an audit trail
	* Steps:
		1. Log in to the application
		2. Navigate to the audit trail deletion page
		3. Confirm deletion
	* Expected results:
		+ Audit trail is deleted successfully
		+ Error message is displayed if deletion fails

#### Version-Migration Focus
* Tests likely to break due to dependency/runtime version changes:
	+ Tests using deprecated APIs or methods
	+ Tests relying on specific Java version features (e.g. Java 8 lambda expressions)
	+ Tests using libraries or frameworks with version-specific dependencies (e.g. Spring, Hibernate)
* Areas to focus on:
	+ Java 17 compatibility
	+ Spring and Hibernate version upgrades
	+ Lombok version compatibility
	+ Jakarta persistence API version compatibility