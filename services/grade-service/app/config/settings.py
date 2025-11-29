from pydantic_settings import BaseSettings


class Settings(BaseSettings):
    app_name: str = "grade-service"
    database_url: str
    jwt_secret: str
    jwt_algorithm: str = "HS256"
    port: int = 8002

    class Config:
        env_file = "../../.env"
        env_file_encoding = "utf-8"


settings = Settings()