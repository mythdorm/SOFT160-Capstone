## System Test: The user does not have enough supplies for the burn

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.
- The user provides insufficient supply quantities (not enough pumpers, no fuel, etc.).

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Enter insufficient supply quantities during input.

- **Expected Output**:
    - If there are NOT enough supplies: `Supplies do not meet minimum requirements.`
    - Supply name: `(Does Not Meet Requirements)`
