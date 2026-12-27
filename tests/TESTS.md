# Test evidence

Environment: OpenJDK 21. Sources compiled with `javac --release 11`. Domain assertions and scripted console input were executed successfully against the reference implementation. See `domain-results.txt`, `menu-input.txt` and `menu-results.txt` for raw evidence.

| Scenario | Input / operation | Expected result | Observed result |
| --- | --- | --- | --- |
| Unique IDs | Create Patient, Doctor, default Patient, invalid Doctor | IDs 1, 2, 3, 4 | IDs 1, 2, 3, 4; PASS |
| Invalid constructor inputs | Blank name, age 121, null specialization, NaN salary | Unknown, 0, Not assigned, 0 | All defaults observed; PASS |
| Invalid setters | Null/blank name, ages -1/121, salary -1/NaN/Infinity, blank specialization | Preserve previous state | Previous values preserved; PASS |
| Add charge | Patient 1: option 6, ID 1, 2000 | 5000 becomes 7000 | Current balance: 7000.0; PASS |
| Pay bill | Option 7, ID 1, 3000 | 7000 becomes 4000 | Current balance: 4000.0; PASS |
| Overpayment | Option 7, ID 1, 5000 | Reject, balance 4000 | Error: transaction rejected; balance 4000.0; PASS |
| Invalid amount | Both operations: 0, -1, NaN, +Infinity, -Infinity | Reject, balance unchanged | All ten operations rejected in domain tests; PASS |
| Nonfinite result | Balance Double.MAX_VALUE, charge Double.MAX_VALUE | Reject overflow, unchanged balance | Rejected; PASS |
| Update specialization | Option 8, doctor ID 4, Cardiology; then option 4 | Appointment shows Cardiology | Updated specialization printed; PASS |
| Display relationships | Options 3 and 4 | Correct doctors, patients, owned details | Both departments and all three rooms printed; reference identity assertions passed; PASS |
| Unknown ID or invalid input | ID 999, doctor ID in patient operation, abc ID/amount, bad menu token, option 99 | Error; menu continues | Correct errors and subsequent menu; PASS |
| Exit | Option 0 | Normal termination | Goodbye!; process exit code 0; PASS |
| Additional checks | Default constructors, ages 0/120, exact payment, blank appointment details, polymorphic toString | Valid values accepted, defaults, correct overrides | All checks passed |

The domain test program uses explicit assertions and throws AssertionError only if a test fails. This test code is separate from the application. The application itself validates console input through Scanner checks.
