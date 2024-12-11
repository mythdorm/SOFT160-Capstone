``## System Test: The user's burn time is not within 2-5 window

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.
- The user provides a burn date that:
  - Is before today. 
  - Is not within the 2-to-5-day future window.

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Enter a burn date outside the acceptable range given

- **Expected Output**: 
  - If burn date is before today: `Burn date must be after today.`
  - If burn date is outside of window: `Burn date must be between 2 and 5 days in the future.`
``