from typing import Generator

from fastapi import Depends, Header, HTTPException, status
from jose import JWTError, jwt
from pydantic import BaseModel

from app.config.settings import settings
from app.database.db import get_session as db_get_session


class TokenUser(BaseModel):
    username: str
    role: str | None = None


def get_session() -> Generator:
    yield from db_get_session()


async def get_current_user(authorization: str | None = Header(None)) -> TokenUser:
    if not authorization or not authorization.startswith('Bearer '):
        raise HTTPException(status_code=status.HTTP_401_UNAUTHORIZED, detail='Missing or invalid Authorization header')

    token = authorization.removeprefix('Bearer ').strip()
    try:
        payload = jwt.decode(token, settings.jwt_secret, algorithms=[settings.jwt_algorithm])
        username: str = payload.get('sub')
        role: str | None = payload.get('role')
        if username is None:
            raise HTTPException(status_code=status.HTTP_401_UNAUTHORIZED, detail='Token missing username')
        return TokenUser(username=username, role=role)
    except JWTError as error:
        raise HTTPException(status_code=status.HTTP_403_FORBIDDEN, detail='Invalid token') from error


async def require_teacher_or_admin(current_user: TokenUser = Depends(get_current_user)) -> TokenUser:
    if current_user.role not in ('ROLE_TEACHER', 'ROLE_ADMIN'):
        raise HTTPException(status_code=status.HTTP_403_FORBIDDEN, detail='Insufficient privileges')
    return current_user