## Manual Test 4: Weather Data Availability

### Objective:
- Verify that the program handles missing weather data gracefully.

### Steps:
1. Enter coordinates for a location with known weather data.
2. Enter coordinates for a location or date without weather data.

- **Expected Output**:
    - Known weather data: Weather details are displayed to the user.
    - Unknown weather data prompts: `The requested data is not available for [date].`
