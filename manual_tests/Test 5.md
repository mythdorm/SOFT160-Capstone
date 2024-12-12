## Manual Test 5: Supply Validation

### Objective:
- Verify that the user can input supplies and the program validates the requirements.

### Steps:
1. Enter correct supply quantities (pumpers, torches, etc.).
2. Enter incorrect supply quantities
   - Example: Land Area = `160 Acres`, Fuel = `1 gallon`.

- **Expected Output**:
    - Correct message if the supply was input correctly:
      - Example: `Drip torches: 3 (Does meet the requirements)`.
    - Invalid inputs (negative, letters) prompt: `Invalid input. Please try again.`
