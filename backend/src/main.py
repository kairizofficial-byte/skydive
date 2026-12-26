import uvicorn
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware

from src.database.session import init_db
from src.routes.auth import router as auth_router
from src.routes.vault import router as vault_router

app = FastAPI(
    title="SkyDive Zero-Knowledge Vault API",
    version="0.1.0",
    description="Zero-Knowledge server-side vault for encrypted API keys"
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.on_event("startup")
async def on_startup():
    await init_db()

app.include_router(auth_router, prefix="/api/v1")
app.include_router(vault_router, prefix="/api/v1")

@app.get("/api/v1/health")
async def health_check():
    return {
        "status": "healthy",
        "service": "skydive-vault",
        "version": "0.1.0",
        "zero_knowledge": True
    }

if __name__ == "__main__":
    uvicorn.run("main:app", host="0.0.0.0", port=8000, reload=True)
