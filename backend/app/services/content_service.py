from app.repositories.content_repository import ContentRepository
from app.schemas.content import QuestContentOut


class ContentService:

    def __init__(self, repository: ContentRepository):
        self.repository = repository

    def get_quest_content(self, quest_id: int) -> QuestContentOut:
        nodes = self.repository.get_nodes(quest_id)
        lessons = self.repository.get_lessons(quest_id)
        return QuestContentOut(quest_id=quest_id, nodes=nodes, lessons=lessons)