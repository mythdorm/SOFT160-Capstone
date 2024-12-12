## System tests: The user provides wrong formatted json files

### Preconditions
- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The apikeys.json file exists in the openweather-rest-and-file-connector/src/main/resources directory
- The tester can compile and run the BurnPlanEvaluationApp.java program.
- The user provides wrong formatted json files

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. When prompted for the file name, provide an incorrectly formatted JSON file.

- **Expected Output**:
Unable to retrieve data. Did you enter a valid JSON file? (i.e. "______.json")
Please enter "New" or a valid JSON filename: 