## System Test: The user's apikey input is either incorrect or does not exist

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.
- The `apikeys.json` file exists and contains an incorrect or nonexistent `openweather_api_key`.

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Enter a misspelled/nonexistent API Key.

- **Expected Output**: `Unable to retrieve data. Did you enter a valid JSON file? (i.e. "______.json")`
