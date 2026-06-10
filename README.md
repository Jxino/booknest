# Zero Trust Gateway

Zero Trust Gateway evaluates identity, device posture, and resource policy before granting short-lived application access.

> Portfolio concept project focused on practical AI and cybersecurity workflows.

## Core Features

- Identity-aware reverse proxy
- Device posture and risk evaluation
- Policy-based resource authorization
- Short-lived session and token management

## Technology

`golang` | `oauth2` | `jwt` | `postgresql` | `redis` | `docker`

## Architecture

1. Go handles the policy enforcement proxy.
1. OAuth2 integrates external identity providers.
1. PostgreSQL stores policies and access history.
1. Redis manages short-lived sessions and revocation state.

## Security Principles

- Default-deny access policy
- Short-lived signed JWT credentials
- Continuous session re-evaluation
- Administrative changes recorded in audit logs

## Project Status

This repository contains a portfolio-ready system design and metadata set. The scope is intentionally limited to a demonstrable concept rather than a production deployment.

## License

MIT License
