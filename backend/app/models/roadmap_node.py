from sqlalchemy import Column, Integer, String

from app.database import Base


class RoadmapNode(Base):
    __tablename__ = "roadmap_nodes"

    id = Column(Integer, primary_key=True, index=True)
    title = Column(String, nullable=False)
    unit = Column(String, nullable=False)
    quest_id = Column(Integer, nullable=False)