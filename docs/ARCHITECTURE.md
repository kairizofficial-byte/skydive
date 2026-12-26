# SkyDive Architecture

## High-Level Overview
SkyDive is a modern personal intelligence system for Android built with a "Privacy First" and "Zero-Knowledge" philosophy.

## Technical Stack

### Android Client
- **Language**: Kotlin 2.1.0+
- **UI Framework**: Jetpack Compose (Material 3)
- **Minimum SDK**: 29 (Android 10)
- **Target SDK**: 35 (Android 15)
- **Architecture**: MVVM + Clean Architecture (Domain, Data, Feature)
- **Dependency Injection**: Hilt
- **Networking**: Ktor / Retrofit (TLS 1.3)
- **Database**: Room (SQLite) with hash-chained audit log
- **Security**: Android Keystore + AES-256-GCM

### Backend Vault (Zero-Knowledge)
- **Language**: Python 3.12+
- **Framework**: FastAPI
- **Database**: SQLite (Async)
- **Cryptography**: Argon2id (KDF), AES-256-GCM
- **Deployment**: `ib-2..ib-9` nodes (Vercel/Cloud-ready)

## Core Components

### 1. Zero-Knowledge Key Vault
Users' AI API keys are encrypted client-side using a locally derived Master Encryption Key (MEK) before being uploaded to the backend. The backend stores only ciphertext.

### 2. Horizon Iris (Dynamic Island)
An original Android overlay system that provides contextual information (AI thinking state, music, notifications) around the camera punch-hole.

### 3. Cortex Router
A dual-path decision engine:
- **Fast Path**: Local heuristics/regex for quick actions (<50ms).
- **Deep Path**: LLM-driven complex reasoning using user-provided API keys.

## Data Flow (Auth)
1. User provides passphrase.
2. Local Argon2id derivation -> MEK.
3. AES-256-GCM unwrap -> DEK.
4. DEK decrypts stored API keys from Backend Vault.
5. Keys stored in Android Keystore for active session.

## CI/CD Pipeline
100% cloud-based via GitHub Actions:
- **android-ci.yml**: Lint, Unit Test, Build Debug APK.
- **android-release.yml**: Sign AAB/APK for release on version tag.
- **backend-ci.yml**: Test, Security Scan, Deploy to ib-node.
