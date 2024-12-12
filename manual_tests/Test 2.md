## Manual Test 2: Get Burn Date

### Objective:
- Verify that the user can select a valid burn date.

### Steps:
1. Run the program
2. Enter a date in the format yyyy-mm-dd:
   - Valid Example: 2024-12-16 (assuming that it is 2024-12-12) 
   - Invalid Examples: 12/15/2024, 2024-15-12.
3. Enter a date outside the 2-to-5-day range.

- **Expected Output**:
    - Invalid date formats or out-of-range dates prompt: `Burn date must be between 2 and 5 days in the future.`
    - If valid, program proceeds to the next step.
