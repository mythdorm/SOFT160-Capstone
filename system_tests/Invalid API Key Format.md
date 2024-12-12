## System Test: API Key is wrong format

### Preconditions
- Ensure the tester has their SSH key associated with the account. 
- Import the `openweather-rest-and-file-connector` module. 
- Modify the `apikeys.json` file to include an invalid API key (e.g., a malformed key or one with the wrong format). 
- Compile and run the `BurnPlanEvaluationApp.java` either from the IDE or the terminal.

### Test
1. Run the BurnPlanEvaluationApp program from the IDE or terminal. 
2. Observe the program’s output when attempting to retrieve data using the distorted API key.

- **Expected Output**:
  - The program should detect the invalid API key and provide a relevant error message, such as:
    `Unable to get API key. Please make sure you have set it up correctly. Program will now exit.`