Feature: Login Action
Scenario Outline:verify Login for Valid inputs
Given user is on Home page
When user clicks on signin link
Then verify title of next page
When user enters "<username>" and "<password>"
And clicks on submit button
Then connect established and display message as Successful
And logout and close

Examples:
| username | password |
| jack | jack123 |
| diya | diya123 |



