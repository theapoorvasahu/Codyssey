from fastapi import APIRouter, Depends
from sqlalchemy.orm import Session

from app.database import get_db
from app.repositories.content_repository import ContentRepository
from app.schemas.content import QuestContentOut
from app.services.content_service import ContentService

router = APIRouter()


@router.get("/quests/{quest_id}/content", response_model=QuestContentOut)
def get_quest_content(quest_id: int, db: Session = Depends(get_db)):
    service = ContentService(ContentRepository(db))
    return service.get_quest_content(quest_id)