from pydantic import BaseModel, EmailStr, Field
from datetime import datetime
from typing import Optional, List
import secrets

class UserRegister(BaseModel):
    email: EmailStr
    password: str = Field(min_length=8)

class UserLogin(BaseModel):
    email: EmailStr
    password: str

class UserResponse(BaseModel):
    id: str
    email: EmailStr
    salt: str
    recovery_code: str

class Token(BaseModel):
    access_token: str
    token_type: str = "bearer"

class TokenPayload(BaseModel):
    user_id: str
    exp: int

def generate_recovery_code() -> str:
    return secrets.token_urlsafe(32)

def generate_salt() -> str:
    return secrets.token_hex(16)