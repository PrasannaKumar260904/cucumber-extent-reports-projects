Feature: Login - The Internet Web App & Rerun failed tests
 
	Background:
		Given I open the login page
		
	@smoke
	Scenario: Successful login
		When I login with username "tomsmith" and password "SuperSecretPassword!"
		Then I should see message containing "You logged into a secure area!"
		And I should be on url containing "/secure"
		
	@negative
	Scenario: Invalid login
		When I login with username "tomsmith" and password "wrong"
		Then I should see message containing "Your password is invalid!"
		
	@rerun_demo
	Scenario: Rerun demo(intentionally failing expectation)
		When I login with username "tomsmith" and password "wrong"
		Then I should see message containing "THIS TEXT IS WRONG ON PURPOSE"