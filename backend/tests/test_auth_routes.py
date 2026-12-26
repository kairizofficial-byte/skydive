"""Tests for Auth API routes"""
import os
import sys

import pytest

sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from httpx import ASGITransport, AsyncClient

from src.main import app


@pytest.mark.asyncio
class TestAuthAPI:
    async def test_register_user(self, db_session):
        async with AsyncClient(
            transport=ASGITransport(app=app), base_url="http://test"
        ) as client:
            response = await client.post(
                "/api/v1/auth/register",
                json={
                    "email": "testuser@example.com",
                    "password": "securePassword123",
                },
            )
            assert response.status_code == 201

    async def test_register_duplicate_user(self, db_session):
        async with AsyncClient(
            transport=ASGITransport(app=app), base_url="http://test"
        ) as client:
            await client.post(
                "/api/v1/auth/register",
                json={
                    "email": "duplicate@example.com",
                    "password": "securePassword123",
                },
            )
            response = await client.post(
                "/api/v1/auth/register",
                json={
                    "email": "duplicate@example.com",
                    "password": "securePassword123",
                },
            )
            assert response.status_code == 400

    async def test_login_user(self, db_session):
        async with AsyncClient(
            transport=ASGITransport(app=app), base_url="http://test"
        ) as client:
            await client.post(
                "/api/v1/auth/register",
                json={
                    "email": "logintest@example.com",
                    "password": "securePassword123",
                },
            )
            response = await client.post(
                "/api/v1/auth/login",
                json={
                    "email": "logintest@example.com",
                    "password": "securePassword123",
                },
            )
            assert response.status_code == 200
            data = response.json()
            assert "access_token" in data
            assert data["token_type"] == "bearer"

    async def test_login_invalid_user(self, db_session):
        async with AsyncClient(
            transport=ASGITransport(app=app), base_url="http://test"
        ) as client:
            response = await client.post(
                "/api/v1/auth/login",
                json={
                    "email": "nonexistent@example.com",
                    "password": "wrongpassword",
                },
            )
            assert response.status_code == 401

    async def test_health_endpoint(self, db_session):
        async with AsyncClient(
            transport=ASGITransport(app=app), base_url="http://test"
        ) as client:
            response = await client.get("/api/v1/health")
            assert response.status_code == 200
            data = response.json()
            assert data["status"] == "healthy"
            assert data["zero_knowledge"] is True
