## System Test: The user inputs an invalid time window

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.
- The user provides: 
  - A valid burn type
  - A valid burn date
  - Invalid start and/or end times for the burn window

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Enter valid burn type and burn date.
3. Enter invalid times for the burn window.

- **Expected Output**:
    - If the start time is before 10:00 AM: `Invalid: Burn start time cannot be before 10:00 AM.`
    - If the end time is after 4:00 PM: `Invalid: Burn time cannot be after 4:00 PM.`
    - If the end time is earlier than the start time: `Invalid: Burn end time cannot be before burn start time.`
