import uuid

from sqlalchemy import Column, DateTime, String, Text
from sqlalchemy.sql import func

from src.database.session import Base


class User(Base):
    __tablename__ = "users"

    id = Column(String, primary_key=True, default=lambda: str(uuid.uuid4()))
    email = Column(String, unique=True, index=True, nullable=False)
    hashed_password = Column(String, nullable=False)
    salt = Column(String, nullable=False)
    recovery_code = Column(String, nullable=False)
    created_at = Column(DateTime, server_default=func.now())
    updated_at = Column(DateTime, server_default=func.now(), onupdate=func.now())

class VaultEntry(Base):
    __tablename__ = "vault_entries"

    id = Column(String, primary_key=True, default=lambda: str(uuid.uuid4()))
    user_id = Column(String, nullable=False, index=True)
    provider = Column(String, nullable=False) # e.g., 'anthropic', 'openai'
    encrypted_key = Column(Text, nullable=False) # Base64 AES-256-GCM
    nonce = Column(String, nullable=False) # Base64
    tag = Column(String, nullable=False) # Base64
    created_at = Column(DateTime, server_default=func.now())
