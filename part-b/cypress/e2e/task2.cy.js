beforeEach(() => { cy.visit('/login'); });
it('checks the login form', () => { cy.get('#username').as('user'); cy.get('@user').should('be.visible').and('not.be.disabled'); cy.get('#password').should('have.attr', 'type', 'password'); cy.get('form#login button').should('contain', 'Login'); });
it('logs in using a custom command', () => { cy.loginAsDemoUser(); cy.get('#flash').should('contain', 'You logged into a secure area!'); cy.get('a[href="/logout"]').should('be.visible'); });
it('shows the username input', () => { cy.get('#username').should('be.visible'); });
it('shows the login heading', () => { cy.get('h2').should('have.text', 'Login Page'); });
it('marks the password input as a password field', () => { cy.get('#password').should('have.attr', 'type', 'password'); });
it('has no logout link before login', () => { cy.get('a[href="/logout"]').should('not.exist'); });
it('uses an alias to fill the username', () => { cy.get('#username').as('username'); cy.get('@username').type('tomsmith').should('have.value', 'tomsmith'); });