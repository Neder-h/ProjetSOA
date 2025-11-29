from fastapi import FastAPI

from app.config.settings import settings
from app.database.db import create_db_and_tables
from app.routers.grades.router import router as grades_router

app = FastAPI(title="grade-service", version="1.0.0")

app.include_router(grades_router)


@app.on_event("startup")
def on_startup():
    create_db_and_tables()


@app.get("/health")
def health():
    return {"service": settings.app_name, "status": "UP"}