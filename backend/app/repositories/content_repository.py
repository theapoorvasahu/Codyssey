from sqlalchemy.orm import Session

from app.models.roadmap_node import RoadmapNode
from app.models.lesson import Lesson


class ContentRepository:

    def __init__(self, db: Session):
        self.db = db

    def get_nodes(self, quest_id: int):
        return (
            self.db.query(RoadmapNode)
            .filter(RoadmapNode.quest_id == quest_id)
            .order_by(RoadmapNode.id)
            .all()
        )


    def get_lessons(self, quest_id: int):
        return (
            self.db.query(Lesson)
            .join(RoadmapNode, Lesson.roadmap_node_id == RoadmapNode.id)
            .filter(RoadmapNode.quest_id == quest_id)
            .order_by(Lesson.id)
            .all()
        )