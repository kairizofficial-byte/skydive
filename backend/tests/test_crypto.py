"""Tests for SkyDive Backend"""
import os
import sys

import pytest

sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from src.models.auth import (
    UserLogin,
    UserRegister,
    generate_recovery_code,
    generate_salt,
)
from src.security.crypto import (
    create_access_token,
    decode_token,
    hash_password,
    verify_password,
)


class TestCrypto:
    def test_hash_and_verify_password(self):
        password = "test_password_123"
        hashed = hash_password(password)
        assert hashed != password
        assert verify_password(password, hashed) is True
        assert verify_password("wrong_password", hashed) is False

    def test_unique_salts(self):
        salt1 = generate_salt()
        salt2 = generate_salt()
        assert salt1 != salt2
        assert len(salt1) == 32
        assert len(salt2) == 32

    def test_recovery_code_length(self):
        code = generate_recovery_code()
        assert len(code) >= 32

    def test_token_creation_and_decoding(self):
        data = {"user_id": "test-user-id", "email": "test@example.com"}
        token = create_access_token(data)
        assert token is not None

        payload = decode_token(token)
        assert payload is not None
        assert payload["user_id"] == "test-user-id"
        assert payload["email"] == "test@example.com"

class TestAuthModels:
    def test_user_register_validation(self):
        user = UserRegister(email="test@example.com", password="securePassword123")
        assert user.email == "test@example.com"
        assert user.password == "securePassword123"

    def test_user_login_model(self):
        user = UserLogin(email="test@example.com", password="password")
        assert user.email == "test@example.com"

    def test_password_min_length(self):
        with pytest.raises(Exception):
            UserRegister(email="test@example.com", password="short")

class TestJWT:
    def test_decode_expired_token(self):
        payload = decode_token("invalid-token")
        assert payload is None

    def test_create_token_with_expiry(self):
        from datetime import timedelta
        data = {"user_id": "user-123"}
        token = create_access_token(data, expires_delta=timedelta(minutes=5))
        assert token is not None
