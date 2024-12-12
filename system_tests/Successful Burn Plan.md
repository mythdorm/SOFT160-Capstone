## System Test: The user inputs are all valid and gives an output for the burn plan

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.
- The tester provides valid inputs for all fields (burn type, date, supplies, etc.).

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Enter valid inputs for all required prompts.

- **Expected Output**:
  - Date burn plan generated on
  - Proposed burn date
  - Burn Location (latitude, longitude, size of area)
  - Land Fuel Type
  - Type of burn
  - Supplies
  - Weather
  - Burn Evaluation: `Desired`, `Acceptable`, `Not Recommended`

