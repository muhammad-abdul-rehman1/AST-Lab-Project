# Part A: Shopping Cart BDD

Java 17+, Maven, Cucumber 7 and JUnit Platform are required. Maven resolves dependencies on the first online run.

## Running

From the AST Lab Project directory in PowerShell:

```powershell
mvn -f part-a/pom.xml test
mvn -f part-a/pom.xml test '-Dcucumber.filter.tags=@smoke'
mvn -f part-a/pom.xml test '-Dcucumber.filter.tags=@regression'
mvn -f part-a/pom.xml test '-Dcucumber.filter.tags=@negative'
mvn -f part-a/pom.xml test '-Dcucumber.filter.tags=not @negative'
```

Add `-o` after `mvn` to use cached dependencies offline. Each run overwrites `part-a/target/cucumber-report.html` and `part-a/target/cucumber-report.json`.

A full-run report snapshot is included as `part-a/cucumber-report.html` and `part-a/cucumber-report.json`. Evidence: `undefined-steps.png`, `passing-22-tests.png`, and `smoke-tag-run.png`.

## Assumptions

An empty cart has no shipping charge and a total of $0. SAVE20 below $100 is accepted but gives no discount. Shipping is calculated after discounts.

After adding the But step, the full suite passed all 22 cases again. The updated run is shown in `passing-22-tests-updated.png`. The report snapshots reflect this run.

The final `@smoke` run passed three selected scenarios with BUILD SUCCESS. See `smoke-tag-run-updated.png` for the run.