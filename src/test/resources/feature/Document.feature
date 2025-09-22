Feature: Token Login page 

Background: 
Given launch browser and load url

#Scenario: Validate the login functionality with valid credentials
#When Provide valid username and password then hit login button
#Then validate that the user logged in successfully

Scenario Outline: Validate the login functionality with valid credentials and Document verification 
When Provide valid username and password then hit login button
Then validate that the user logged in successfully
When click showData button 
And click get details button
And click passport type field and select passport type
And provide surname "<SurName>" and given name "<GivenName>"
And choose gender "<Gender>"
And provide nationalID "<NationalID>"
And choose nationality "<Nationality>"
And provide date of birth "<DateOfBirth>" 
And provide mobile number "<Mobile>"
And select birth country "<BirthCountry>"
And provide place of birth "<PlaceOfBirth>"
And choose permanent address country "<PermCountry>" and provide address "<PermAddress>"
And Click Same as the Permanent Address check box
And Click Save & next button
Then validate that the document is verified successfully

Examples: 

| SurName | GivenName | Gender | NationalID | Nationality | DateOfBirth | Mobile | BirthCountry | PlaceOfBirth | PermCountry | PermAddress |
| Mahe | Star | Male | d9848979 | MAL56755 | 1998-05-18 | 996645162 | MALAWI | MALAWI | MALAWI | 02ihihi |

