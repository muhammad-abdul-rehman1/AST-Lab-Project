# Part B: Cypress

Practice site: https://the-internet.herokuapp.com (public demo). The login tests use the credentials displayed on its login page.

## Setup and run
From the `part-b` directory, run `npm install`, then `npm test` for headless execution or `npm run open` for the Cypress UI.

`cypress/e2e/task1.cy.js` covers login, navigation and checkbox interactions. `cypress/e2e/task2.cy.js` demonstrates assertions, an alias, a negative assertion, a custom command and beforeEach. The custom command is in `cypress/support/commands.js`.

## Difficulties and limitations
The first challenge was identifying stable selectors for inputs and navigation links on the public practice site. The tests use IDs where available and href selectors for links, with positional selectors for the two checkboxes. Shared setup visits the login page before each Task 2 test, while a custom command keeps the public demo login sequence together. Because the site is external, changes or outages can affect results. The first headless run passed 13 of 14 tests; the failed heading assertion was corrected, and a rerun was started. The rerun passed all 14 tests; `passing-tests.png` captures the summary.

Task 1 also visits two pages in sequence and submits a file-upload form using a generated test file. The updated headless run passed 16 of 16 tests; `passing-16-tests-updated.png` captures the summary.