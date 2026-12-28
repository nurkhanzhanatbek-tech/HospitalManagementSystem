# HospitalManagementSystem

This console program keeps track of three patients, three doctors and their appointments. It starts with fictional data each time you run it. All bills are in KZT.

## Run

Use JDK 17 or later. In IntelliJ IDEA, open the project folder, choose a JDK and mark src as Sources Root if necessary. Run Main.main(). No libraries or external services are needed.

From the project root in PowerShell or a Unix shell:

```sh
javac --release 17 -d out src/*.java test/DomainTest.java
java -cp out Main
```

## Try it

Enter one answer per line. The first patient starts with a bill of 5000 KZT.

1. Choose 6, enter patient ID 1 and charge 2000. The balance becomes 7000.
2. Choose 7, enter ID 1 and pay 3000. The balance drops to 4000.
3. Try paying 5000. The program rejects it and keeps the balance at 4000.
4. Choose 8, enter doctor ID 4 and type Pediatric Neurology. Check options 4 and 3. Both show the change because they use the same doctor.
5. Enter 0 to exit.

## How the classes work

[Class diagram](docs/UML.pdf)

Patient and Doctor both extend Person directly. Their indirect superclass is Object. Both override toString() and displayInfo(). When Main loops over a Person array, Java chooses the right displayInfo() for each object. The subclasses can use the protected id but need getters for the private name and age.

A department holds a group of doctors (aggregation). An appointment links an existing doctor and patient (association). It creates its own AppointmentDetails and keeps that reference private and final (composition).

Patient implements Billable. Its balance has no setter. The field is a double as required, but the calculations use BigDecimal to avoid a tiny leftover balance on ordinary decimal payments. Person.hasText() is package-private so Department and AppointmentDetails can reuse it.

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
| Charge or pay 1e-99 on 4000 | Reject amounts too small to change the balance | Both false, 4000.0 |
| Add MAX_VALUE to MAX_VALUE | Prevent overflow | False, original balance retained |
| Pay the full 4000 balance | Clear the bill | 0.0 |
| Charge 0.10 and 0.20 on a zero balance, then pay 0.30 | Clear the balance | 0.0 |
| 8 / 4 / Pediatric Neurology, then 4 and 3 | Updated doctor in both views | New value in both views |
| 3 and 4 | Two departments, three visits and linked people | Correct lists, first visit Amina and Ali, room 201 at 09:00 |
| 5 / 999, abc, 9 | Report errors and repeat | Unknown ID and two invalid menu messages, continued |
| 6 / 4, 8 / 1 | Reject incorrect roles | Patient ID required, Doctor ID required |
| Blank room | Reject missing details | IllegalArgumentException caught by test |
| 0 | Normal exit | Goodbye, exit code 0 |
