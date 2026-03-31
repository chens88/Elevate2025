# README #

## Technical Requirements: ##
- [ ] Build an online banking service as a group 
  - [ ] Create a web-based front end that supports:
    - [ ] Registering customer 
    - [ ] Log in with id (username)
    - [ ] Create new bank account 
    - [ ] Create additional accounts (ie. Checkings and Savings)
    - [ ] Close account & withdraw all money
    - [ ] View all transactions associated with account 
    - [ ] Transfer money to another account 
  - [ ] Download mock set of backend services to test front end -- run docker (see semlr)
  - [ ] Provide a full set of working RESTful services to support the UI
    - [ ] Use the debugging tools in browser to examine the request and responses sent by the provided web based user interface and the mock backend services

## Functional Requirements: ##
- [ ] Enable a customer to register with the bank providing at least their name
  - [ ] Once registered as a customer, they should be issued with a customer identification number
- [ ] The customer should be able to login to the system with their identification number, and see a list of their bank accounts. 
  - [ ] For each account the name of the account, account number, sort code (routing number) and current balance should be displayed and available.
- [ ] Customers should be able to create new bank accounts; 
  - [ ] when they create a bank account they should pick a name for the account (e.g. My Savings Account), 
  - [ ] they can set the opening balance
  - [ ] account should be created with a unique account number, and account numbers should never be re-used.
- [ ] If a customer has an account, they should be able to close the account. 
  - [ ] the funds should be returned to the customer in cash after they close account
  - [ ] the account number associated with the account should never be re-usable.
- [ ] The customer should be able to view all of the transaction details for their account
  - [ ] View includes the date/time of the transaction, the type of transaction and the value of the transaction.
- [ ] The customer should be able to deposit funds into a bank account that they own.
- [ ] The customer should be able to withdraw funds from a bank account they own. 
  - [ ] an account can have an overdraft facility (optional)
- [ ] The customer should be able to transfer funds from an account they own, to any account as long as they know the account number and sort code (routing number) for the account.

## Stretch Goals: ##
- [ ] Provide persistence of customers, accounts and transactions into a database.
- [ ] Develop a new and improved user interface using a web toolkit such as Angular or React.
- [ ] Package your application up as a docker container so that it can be deployed more easily.
- [ ] Work with another team to connect your banks together, so that customers can transfer funds from an account with your bank, to an account with another bank.
- [ ] Any other features not asked for that might be useful for customers of your bank.
    
## Task List ##
- [X] Setup Git repository to use across the team
- [X] Set up JIRA to track progress
- [X] Set up SpringBoot Project
- [ ] Review the requirements and create UML diagram

# Fields & Methods #

## Bank Project Application ##
- [ ] 'public static void main(String args)'
      //instantiates all required classes with valid arguments, dependency injection, and run controller

### Data Layer (Repository) ###
- [ ] 

## Domain Layer (Service/Business Logic) ##

  ### LogInInterface ###
    - [ ] createAccount()
    - [ ] logInAccount()
    - [ ] logOutAccount()

  ### LogInAccountService ### 
    - [ ] create list accounts
    - [ ] implement methods from logInInterface

  ### UserServiceInterface ### 
    - [ ] 

  ### UserAccountService ### 
    - [ ] create list accounts
    - [ ] implement methods from logInInterface

  ### AccountServiceInterface ### 
    - [ ] 

  ### AccountTransactionsService ### 
    

## UI Layer ##
  ### UserController ###
    - [ ]

  ### AccountController ###
    - [ ]

## Tests ##
- [ ]