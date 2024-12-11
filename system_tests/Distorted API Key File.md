## System Test: API Key is there but has errors

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The `apikeys.json` file contains invalid JSON, such as:
    - Missing closing brackets or braces.
    - Incorrect string formatting
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.

- **Expected Output**: `Unable to get API key. Please make sure you have set it up correctly. Program will now exit.`
