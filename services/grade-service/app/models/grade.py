from __future__ import annotations

from datetime import datetime
from typing import Optional

from sqlmodel import Field, SQLModel


class GradeBase(SQLModel):
    student_id: int
    course_id: int
    value: float
    description: Optional[str] = None


class Grade(GradeBase, table=True):
    id: Optional[int] = Field(default=None, primary_key=True)
    created_at: Optional[datetime] = Field(default_factory=datetime.utcnow)


class GradeCreate(GradeBase):
    pass


class GradeUpdate(SQLModel):
    value: Optional[float] = None
    description: Optional[str] = None


class GradeRead(GradeBase):
    id: int
    created_at: Optional[datetime]