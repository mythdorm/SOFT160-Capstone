## System Test: API Key not put in repository

### Preconditions

- Repository exists on <git.unl.edu>
- Repository is cloned on local file system
- Local copy of repository is up to date with remote
- Tester has access to repository, with SSH public key associated with account on <git.unl.edu>
- The tester has imported their `openweather-rest-and-file-connector` as a module
- The tester has not followed the correct instructions to add their API key inside
  `openweather-rest-and-file-connector/src/main/resources/apikeys.json`
- The tester is able to compile and run `BurnPlanEvaluationApp.java`

### Test

1. Run the program in the IDE or from terminal.

- **Expected Output**: `Unable to get API key. Please make sure you have set it up correctly. Program will now exit.`
- 