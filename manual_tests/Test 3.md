## Manual Test 3: Get Time Frame

### Objective:
- Verify that the program correctly identifies the time frame based on the burn type.

### Steps:
1. Run the program and select a burn type:
    - `HEADFIRE` -> Expected Time Window: `MIDDAY_TO_LATE_AFTERNOON`
    - `BLACKLINE` -> Expected Time Window: `MIDMORNING_TO_LATE_AFTERNOON`
2. Enter a valid start and end time for the burn.
    - Example: Start = 11:00 AM, End = 3:00 PM

- **Expected Output**:
    - Correct time window is displayed for the selected burn type
    - Invalid time window (Before 10:00 AM, After 4:00 PM) prompt: `Invalid: Burn start time cannot be before 10:00 AM.` or `Invalid: Burn end time cannot be after 4:00 PM.`
    - If valid, program proceeds to the next step.
