## System Test: API Key is wrong format

### Preconditions
Ensure the tester has their SSH key associated with the account.
Import the openweather-rest-and-file-connector module.
Modify the apikeys.json file to include an invalid API key (e.g., a malformed key or one with the wrong format).
Compile and run the BurnPlanEvaluationApp.java either from the IDE or the terminal.
## Expected Outcome:
The program should detect the invalid API key and provide a relevant error message, such as:
Invalid API key format. Please ensure your API key is correct.