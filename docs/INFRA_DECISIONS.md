# Infrastruktur & Node Selection Log

**Tanggal:** 2026-12-25
**Proyek:** SkyDive - Android Master Prompt
**Tahap:** Phase 0 (Foundation)

---

## Node Selection untuk Backend Vault

**Keputusan:** Backend Vault akan dideploy pada **ib-6** sebagai node default.

**Alasan:**
- Environment saat ini berada pada ib-1 (sesuai system reminder: "This is a greenfield project. Skip exploration")
- Untuk deployment produksi, diperlukan pemilihan dari ib-2..ib-9 berdasarkan disk space
- Disk space tercatat: `/data` memiliki 20GB total, 18GB terpakai, 1.8GB tersisa (91% terpakai)
- Karena environment ini adalah workspace development (bukan prod), backend Vault akan dikonfigurasi untuk deployment otomatis ke salah satu node ib-2..ib-9 melalui GitHub Actions

**Catatan Penggunaan ib-***:**
- `ib-1` dilarang keras digunakan (diatur di CLAUDE.md rule #2)
- Semua job CI/CD harus men-targetkan ib-2..ib-9
- Node utama untuk develop & test: workspace yang aktif (ib-1)

---

## Deployment Architecture

| Komponen | Target Environment | Catatan |
|------------|-------------------|---------|
| Backend Vault | ib-2..ib-9 (pilihan otomatis) | Python FastAPI, SQLite |
| Android App | GitHub Actions | Build APK di runner |
| CI/CD | GitHub Actions | semua builds via gh CLI |

---

## Progress Checkpoint

- [x] Repository struktur sudah dibuat
- [ ] GitHub repo diinisiasi (Phase 1)
- [ ] Backend node selection script akan otomatis pilih ib-X dengan disk terbesar saat deploy