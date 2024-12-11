## System Test: API Key exists but there is no user input

### Preconditions

- The repository is properly cloned and up-to-date with the remote repository
- The tester has access to the repository and the necessary SSH keys to set up for git.unl.edu
- The `apikeys.json` file exists in the `openweather-rest-and-file-connector/src/main/resources` directory
- The tester deliberately provides invalid or no input for any of the following fields during execution:
  - Burn type 
  - Date 
  - Latitude/Longitude
  - Time of burn
  - Land fuel type
  - Ban on burning
  - Acres
  - Supplies
  - Cold front
- The tester can compile and run the `BurnPlanEvaluationApp.java` program.

### Test

1. Run the BurnPlanEvaluationApp program in the IDE or from the terminal.
2. Provide invalid or empty inputs when prompted.

- **Expected Output**: 
  - If invalid burn type input: `Invalid input: Burn type must be between 1 and 3 (inclusive)`
  - If invalid date: `Burn date is the wrong format. `
  - If invalid latitude/longitude: `Invalid input: Please enter a valid number.`
  - If invalid time of burn: `Invalid time format. Please use the format 'Hour:Minutes AM/PM'.`
  - If invalid land fuel type: `Invalid input: Land fuel type must be between 1 and 2 (inclusive)`
  - If invalid ban on burning declared: `Invalid input: Input must be either "Y" or "N"`
  - If invalid number of acres being burned: `Invalid input: Please enter a valid number.`
  - If invalid number of supplies: `Invalid input: Please enter a valid number.`
  - If invalid cold front: `Invalid input: Input must be either "Y" or "N"`
  
