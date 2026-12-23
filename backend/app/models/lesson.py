from sqlalchemy import Column, ForeignKey, Integer, String

from app.database import Base


class Lesson(Base):
    __tablename__ = "lessons"

    id = Column(Integer, primary_key=True, index=True)
    roadmap_node_id = Column(Integer, ForeignKey("roadmap_nodes.id"))
    title = Column(String, nullable=False)
    content = Column(String)
    xp_reward = Column(Integer)