## System tests: The user provides unvalid date in json files

### Preconditions
- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The apikeys.json file exists in the openweather-rest-and-file-connector/src/main/resources directory
- The tester can compile and run the BurnPlanEvaluationApp.java program.
- The user provides unvalid date in json files

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Users provide unvalid date for the json files

- **Expected Output**:
The requested data is not available for " + date + ". Please ensure the date is valid and matches the data in the JSON file.