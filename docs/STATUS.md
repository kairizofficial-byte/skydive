# SkyDive - Project Status

**Last Updated:** 2026-12-26
**Phase:** Phase 0 -> Phase 1 (Foundation)
**Active Tasks:** Security audit, CI/CD verification

---

## Completed (Phase 0)

- [x] Repository monorepo structure initialized
- [x] Infrastructure decision documented (`docs/INFRA_DECISIONS.md`)
- [x] Third-party licenses recorded (`docs/THIRD_PARTY_LICENSES.md`)
- [x] Architecture documented (`docs/ARCHITECTURE.md`)
- [x] GitHub Actions workflows created
  - `.github/workflows/android-ci.yml` (with `workflow_dispatch`)
  - `.github/workflows/backend-ci.yml` (with `workflow_dispatch`)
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
- [x] Security audit completed
  - Hardcoded JWT_SECRET removed (now required from environment)
  - RuntimeError raised if JWT_SECRET not set in production
  - `.env.example` created for configuration documentation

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
| AT-01 | ❌ | GitHub Actions CI fails due to account payment/spending limit (needs manual resolution at github.com/settings/billing) |
| AT-02 | ✅ | Zero-Knowledge design implemented and tested |
| AT-03 | ⏳ | Clear Data recovery flow needs implementation |
| AT-04 | ⏳ | Tenant isolation needs test |
| AT-05 | ✅ | Recovery code flow implemented |
| AT-06 | ⏳ | Multi-Faith toggle UI needed |
| AT-07 | ✅ | ib-1 excluded from config (verified) |
| AT-08 | ⏳ | Audit log table exists, hash-chain implementation needed |

---

## Next Milestones
1. Resolve GitHub Actions billing issue → verify workflows turn GREEN
2. Backend deployment to ib-node
3. Android Debug APK build verification
4. Integration testing (Login -> Vault -> Key Storage)

---

## GitHub Actions Status

**Commit SHA:** `39456a8` - security: remove hardcoded JWT_SECRET default value

**Workflow URLs:**
- Android CI: https://github.com/kairizofficial-byte/skydive/actions/runs/51923732928
- Backend CI: https://github.com/kairizofficial-byte/skydive/actions/runs/51923741966

**APK Artifact:** `skydive-debug-apk` (defined in workflow)

**Blocking Issue:** Both workflows fail with error:
> "The job was not started because recent account payments have failed or your spending limit needs to be increased"

**Resolution Required:** Visit https://github.com/settings/billing to resolve payment/spending limit issues, then re-dispatch workflows.