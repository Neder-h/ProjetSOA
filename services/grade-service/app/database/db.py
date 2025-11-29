from sqlmodel import SQLModel, Session, create_engine

from app.config.settings import settings


engine = create_engine(settings.database_url, echo=True)


def create_db_and_tables() -> None:
    SQLModel.metadata.create_all(engine)


def get_session():
    session = Session(engine)
    try:
        yield session
    finally:
        session.close()