"""Authentication routes for SkyDive Vault API."""
import secrets

from fastapi import APIRouter, Depends, HTTPException, status
from sqlalchemy import select
from sqlalchemy.ext.asyncio import AsyncSession

from src.database.session import get_db
from src.models.auth import Token, UserLogin, UserRegister, UserResponse
from src.models.user import User
from src.security.crypto import (
    create_access_token,
    hash_password,
    verify_password,
)

router = APIRouter(prefix="/auth", tags=["auth"])


@router.post(
    "/register",
    response_model=UserResponse,
    status_code=status.HTTP_201_CREATED,
)
async def register(
    user_in: UserRegister, db: AsyncSession = Depends(get_db)
):
    result = await db.execute(
        select(User).where(User.email == user_in.email)
    )
    if result.scalar_one_or_none():
        raise HTTPException(
            status_code=400, detail="Email already registered"
        )

    salt = secrets.token_hex(16)
    recovery_code = secrets.token_urlsafe(32)

    new_user = User(
        email=user_in.email,
        hashed_password=hash_password(user_in.password + salt),
        salt=salt,
        recovery_code=recovery_code,
    )

    db.add(new_user)
    await db.commit()
    await db.refresh(new_user)

    return UserResponse(
        id=new_user.id,
        email=new_user.email,
        salt=new_user.salt,
        recovery_code=new_user.recovery_code,
    )


@router.post("/login", response_model=Token)
async def login(user_in: UserLogin, db: AsyncSession = Depends(get_db)):
    result = await db.execute(
        select(User).where(User.email == user_in.email)
    )
    user = result.scalar_one_or_none()

    if not user or not verify_password(
        user_in.password + user.salt, user.hashed_password
    ):
        raise HTTPException(
            status_code=status.HTTP_401_UNAUTHORIZED,
            detail="Incorrect email or password",
            headers={"WWW-Authenticate": "Bearer"},
        )

    access_token = create_access_token(
        data={"sub": user.id, "email": user.email}
    )
    return Token(access_token=access_token, token_type="bearer")
