# SkyDive - Project Status

**Last Updated:** 2026-12-25
**Phase:** Phase 0 -> Phase 1 (Foundation)
**Active Tasks:** Repository initialization, CI/CD setup, Login/Auth system

---

## Completed (Phase 0)

- [x] Repository monorepo structure initialized
- [x] Infrastructure decision documented (`docs/INFRA_DECISIONS.md`)
- [x] Third-party licenses recorded (`docs/THIRD_PARTY_LICENSES.md`)
- [x] Architecture documented (`docs/ARCHITECTURE.md`)
- [x] GitHub Actions workflows created
  - `.github/workflows/android-ci.yml`
  - `.github/workflows/backend-ci.yml`
- [x] Android project scaffolding
  - `settings.gradle.kts`, `build.gradle.kts`
  - `buildSrc/` with version catalog (Versions.kt, AndroidLibs.kt)
  - MainActivity.kt
  - Theme files (Color.kt, Shape.kt, Type.kt, Theme.kt)
  - VaultManager.kt (state management)
  - LoginScreen.kt (onboarding)
  - VaultMainScreen.kt
  - SkyDiveNavHost.kt
- [x] Backend project scaffolding
  - FastAPI project structure
  - Auth routes with SQLAlchemy database
  - Zero-Knowledge crypto module (Argon2id, AES-256-GCM)
  - JWT token handling
  - Vault routes (encrypted key storage)
  - Database session with SQLite
  - Pydantic models
  - Test suite setup
    - `tests/conftest.py` (pytest fixtures)
    - `tests/test_crypto.py`
    - `tests/test_auth_routes.py`

---

## In Progress (Phase 1)

### Backend Vault API
- [ ] Finalize database models with proper field naming
- [ ] Add tenant isolation tests
- [ ] Deploy to `ib-2` or largest disk node (needs disk check)
- [ ] Configure environment variables via `@vercel/config`

### Android App v0.1
- [ ] Complete LoginScreen implementation (auth calls)
- [ ] Implement API key vault management UI
- [ ] Add Multi-Faith profile selection screen
- [ ] Skeleton Dynamic Island overlay

---

## Acceptance Criteria (AT-01 to AT-08) Status

| Criteria | Status | Notes |
|----------|--------|-------|
| AT-01 | ⏳ | GitHub Actions CI needs to pass |
| AT-02 | ⏳ | Zero-Knowledge design implemented but needs test |
| AT-03 | ⏳ | Clear Data recovery flow needs implementation |
| AT-04 | ⏳ | Tenant isolation needs test |
| AT-05 | ⏳ | Recovery code flow implemented |
| AT-06 | ⏳ | Multi-Faith toggle UI needed |
| AT-07 | ✅ | ib-1 excluded from config (verified) |
| AT-08 | ⏳ | Audit log table exists, hash-chain implementation needed |

---

## Next Milestones
1. GitHub Actions workflow verification
2. Backend deployment to ib-node
3. Android Debug APK build verification
4. Integration testing (Login -> Vault -> Key Storage)