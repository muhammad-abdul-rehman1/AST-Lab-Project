# Part C: SQL injection — defensive notes

Status: This is a conceptual note, not a completed DVWA practical. No database compromise, schema enumeration, or credential extraction was performed.

SQL injection occurs when untrusted input is treated as query syntax rather than data. Hiding error messages alone does not fix the underlying vulnerability.

Defenses: use parameterized queries, validate input types and allowlist identifiers, restrict database privileges, show generic errors while logging securely, and add regression tests in an isolated environment with synthetic data.