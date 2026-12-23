from fastapi import FastAPI
from app.api.v1.languages import router as language_router
from app.api.v1.content import router as content_router
from app.database import Base, engine
import app.models

app = FastAPI(
    title="Codyssey API",
    description="Backend API for Codyssey - Learn Programming Like a Game",
    version="1.0.0"
)

Base.metadata.create_all(bind=engine)

from app.seed import seed_if_empty
seed_if_empty()

@app.get("/")
def root():
    return {
        "message": "Welcome to Codyssey!",
        "status": "running"
    }


@app.get("/health")
def health_check():
    return {
        "status": "healthy"
    }

app.include_router(
    language_router,
    prefix="/api/v1",
    tags=["Languages"]
)

app.include_router(
    content_router,
    prefix="/api/v1",
    tags=["Content"]
)