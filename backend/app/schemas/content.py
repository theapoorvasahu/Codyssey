from pydantic import BaseModel, ConfigDict
from pydantic.alias_generators import to_camel


class ApiModel(BaseModel):
    model_config = ConfigDict(
        from_attributes=True,
        alias_generator=to_camel,
        populate_by_name=True,
    )


class LessonOut(ApiModel):
    id: int
    roadmap_node_id: int
    title: str
    content: str
    xp_reward: int


class RoadmapNodeOut(ApiModel):
    id: int
    quest_id: int
    title: str
    unit: str


class QuestContentOut(ApiModel):
    quest_id: int
    nodes: list[RoadmapNodeOut]
    lessons: list[LessonOut]