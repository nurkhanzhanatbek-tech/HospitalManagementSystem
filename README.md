# HospitalManagementSystem

A Java console application for managing fictional patients, doctors, departments, appointments and patient bills. All data lives in memory and resets on restart. Amounts are in KZT. This is a classroom demonstration using double as required by the assignment.

## Run

Use JDK 17 or later. In IntelliJ IDEA, open the project folder, choose a JDK and mark src as Sources Root if necessary. Run Main.main(). No libraries or external services are needed.

From the project root in PowerShell or a Unix shell:

```sh
javac --release 17 -d out src/*.java test/DomainTest.java
java -cp out Main
```

Use one line per answer. Patients have IDs 1–3 and doctors 4–6. Options 1–4 list patients, doctors, departments and appointments. Option 5 finds a person. Options 6 and 7 charge and pay a bill. Option 8 updates a specialization. Enter 0 to exit.

Try 8, 4, Pediatric Neurology, then 4 on separate lines. The first appointment now shows the new specialty. Choose 3 to verify the department sees it too.

## Design

[UML domain diagram](docs/UML.pdf)

- Person is the direct superclass of Patient and Doctor. Object is their indirect superclass. The shared static counter assigns each person an ID exactly once. Patient reads protected id directly and uses getters for the private name and age.
- Main passes a mixed Person array to showPeople. Each displayInfo call selects the implementation for the actual object. Each class overrides Object.toString to supply its own text.
- Billable exposes two operations. Patient checks amounts, prevents overflow and rejects overpayment without exposing a balance setter.
- Department aggregates existing doctors. It copies the array so that replacing an external array element cannot change the roster. The doctor objects themselves are shared.
- Appointment associates one existing doctor with one existing patient. It constructs and privately owns its immutable AppointmentDetails. The details cannot be supplied or replaced from outside.
- Person.hasText has package visibility. Department and AppointmentDetails use it to reject blank input. Date and time are labels, checked for nonblank text only.

## Reproduce the tests

Compile as above. Run the following in PowerShell:

```powershell
java -cp out DomainTest
Get-Content test/menu.txt | java -cp out Main
```

In Bash, use `java -cp out Main < test/menu.txt` for the second command. Each command starts a fresh JVM. The billing rows below run in order. See [domain checks](docs/domain-results.txt) and [menu transcript](docs/menu-results.txt). Redirected input is stored separately in [menu.txt](test/menu.txt).

| Input or action | Expected | Observed |
|---|---|---|
| Construct Patient, Doctor, Patient(), Doctor() | Unique consecutive IDs | 1, 2, 3, 4 |
| Null name, age -2 or 121, NaN salary | Safe defaults | Unknown, 0, 0.0 |
| Set name to null, age to 121, salary to -8 after valid values | Preserve old fields | Sam, 120, 900.0 |
| 6 / 1 / 2000 on 5000 | 7000 | 7000.0 |
| 7 / 1 / 3000 | 4000 | 4000.0 |
| 7 / 1 / 5000 | Reject and preserve 4000 | Rejected, 4000.0 |
| Charge and pay 0, -1, NaN and both infinities | Reject all | All false, 4000.0 |
| Add MAX_VALUE to MAX_VALUE | Prevent overflow | False, original balance retained |
| 8 / 4 / Pediatric Neurology, then 4 and 3 | Updated doctor in both views | New value in both views |
| 3 and 4 | Two departments, three visits and linked people | Correct lists, first visit Amina and Ali, room 201 at 09:00 |
| 5 / 999, abc, 9 | Report errors and repeat | Unknown ID and two invalid menu messages, continued |
| 6 / 4, 8 / 1 | Reject incorrect roles | Patient ID required, Doctor ID required |
| Blank room | Reject missing details | IllegalArgumentException caught by test |
| 0 | Normal exit | Goodbye, exit code 0 |

