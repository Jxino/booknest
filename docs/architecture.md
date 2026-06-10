# Architecture

## Overview

Zero Trust Gateway evaluates identity, device posture, and resource policy before granting short-lived application access.

## Data Flow

1. Go handles the policy enforcement proxy.
1. OAuth2 integrates external identity providers.
1. PostgreSQL stores policies and access history.
1. Redis manages short-lived sessions and revocation state.

## Design Goals

- Keep security decisions explainable and reviewable.
- Separate ingestion, analysis, and presentation concerns.
- Preserve evidence integrity without retaining unnecessary sensitive data.
- Allow individual components to scale independently.
