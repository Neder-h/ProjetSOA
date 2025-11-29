from typing import List, Optional

from fastapi import APIRouter, Depends, HTTPException, status
from sqlmodel import Session, select

from app.dependencies.dependencies import (
    get_current_user,
    get_session,
    require_teacher_or_admin,
)
from app.models.grade import Grade, GradeCreate, GradeRead, GradeUpdate

router = APIRouter(prefix="/grades", tags=["grades"])


@router.get("/", response_model=List[GradeRead])
def list_grades(
    session: Session = Depends(get_session),
    user=Depends(get_current_user),
) -> List[GradeRead]:
    statement = select(Grade)
    return session.exec(statement).all()


@router.get("/student/{student_id}", response_model=List[GradeRead])
def grades_for_student(
    student_id: int,
    session: Session = Depends(get_session),
) -> List[GradeRead]:
    statement = select(Grade).where(Grade.student_id == student_id)
    return session.exec(statement).all()


@router.get("/course/{course_id}", response_model=List[GradeRead])
def grades_for_course(
    course_id: int,
    session: Session = Depends(get_session),
) -> List[GradeRead]:
    statement = select(Grade).where(Grade.course_id == course_id)
    return session.exec(statement).all()


@router.post("/", response_model=GradeRead, status_code=status.HTTP_201_CREATED)
def create_grade(
    grade_in: GradeCreate,
    session: Session = Depends(get_session),
    _: object = Depends(require_teacher_or_admin),
) -> GradeRead:
    grade = Grade.from_orm(grade_in)
    session.add(grade)
    session.commit()
    session.refresh(grade)
    return grade


@router.put("/{grade_id}", response_model=GradeRead)
def update_grade(
    grade_id: int,
    grade_in: GradeUpdate,
    session: Session = Depends(get_session),
    _: object = Depends(require_teacher_or_admin),
) -> GradeRead:
    grade = session.get(Grade, grade_id)
    if not grade:
        raise HTTPException(status_code=status.HTTP_404_NOT_FOUND, detail="Grade not found")

    if grade_in.value is not None:
        grade.value = grade_in.value
    if grade_in.description is not None:
        grade.description = grade_in.description

    session.add(grade)
    session.commit()
    session.refresh(grade)
    return grade


@router.delete("/{grade_id}", status_code=status.HTTP_204_NO_CONTENT)
def delete_grade(
    grade_id: int,
    session: Session = Depends(get_session),
    _: object = Depends(require_teacher_or_admin),
) -> None:
    grade = session.get(Grade, grade_id)
    if not grade:
        raise HTTPException(status_code=status.HTTP_404_NOT_FOUND, detail="Grade not found")
    session.delete(grade)
    session.commit()


def _calculate_average(grades: List[Grade]) -> Optional[float]:
    if not grades:
        return None
    total = sum(grade.value for grade in grades)
    return total / len(grades)


@router.get("/student/{student_id}/average")
def average_for_student(
    student_id: int,
    session: Session = Depends(get_session),
) -> dict:
    statement = select(Grade).where(Grade.student_id == student_id)
    grades = session.exec(statement).all()
    return {"student_id": student_id, "average": _calculate_average(grades)}


@router.get("/student/{student_id}/course/{course_id}/average")
def average_for_student_course(
    student_id: int,
    course_id: int,
    session: Session = Depends(get_session),
) -> dict:
    statement = select(Grade).where(
        Grade.student_id == student_id, Grade.course_id == course_id
    )
    grades = session.exec(statement).all()
    return {"student_id": student_id, "average": _calculate_average(grades)}