# Security Model

## Controls

- Default-deny access policy
- Short-lived signed JWT credentials
- Continuous session re-evaluation
- Administrative changes recorded in audit logs

## Threat Assumptions

- External input is untrusted and must be validated.
- Credentials and secrets never belong in the repository.
- Automated findings require human review before consequential action.
- Logs must support investigation without exposing sensitive payloads.
