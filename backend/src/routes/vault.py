from typing import List

from fastapi import APIRouter, Depends, HTTPException, Security, status
from fastapi.security import HTTPAuthorizationCredentials, OAuth2PasswordBearer
from pydantic import BaseModel, ConfigDict
from sqlalchemy import select
from sqlalchemy.ext.asyncio import AsyncSession

from src.database.session import get_db
from src.models.user import VaultEntry
from src.security.crypto import decode_token

router = APIRouter(prefix="/vault", tags=["vault"])
oauth2_scheme = OAuth2PasswordBearer(tokenUrl="/api/v1/auth/token")

class VaultSecretCreate(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    provider: str
    encrypted_key: str
    nonce: str
    tag: str

class VaultSecretResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    provider: str
    encrypted_key: str
    nonce: str
    tag: str

async def get_current_user_id(
    credentials: HTTPAuthorizationCredentials = Security(oauth2_scheme)
) -> str:
    token = credentials.credentials
    payload = decode_token(token)
    if not payload or "sub" not in payload:
        raise HTTPException(
            status_code=status.HTTP_401_UNAUTHORIZED,
            detail="Invalid or expired token",
            headers={"WWW-Authenticate": "Bearer"},
        )
    return payload["sub"]

@router.post("/keys", response_model=VaultSecretResponse)
async def store_key(
    secret: VaultSecretCreate,
    user_id: str = Depends(get_current_user_id),
    db: AsyncSession = Depends(get_db)
):
    new_entry = VaultEntry(
        user_id=user_id,
        provider=secret.provider,
        encrypted_key=secret.encrypted_key,
        nonce=secret.nonce,
        tag=secret.tag
    )
    db.add(new_entry)
    await db.commit()
    await db.refresh(new_entry)
    return new_entry

@router.get("/keys", response_model=List[VaultSecretResponse])
async def list_keys(
    user_id: str = Depends(get_current_user_id),
    db: AsyncSession = Depends(get_db)
):
    result = await db.execute(select(VaultEntry).where(VaultEntry.user_id == user_id))
    return result.scalars().all()
