from app.database import SessionLocal
from app.models.roadmap_node import RoadmapNode
from app.models.lesson import Lesson


def seed_if_empty():
    db = SessionLocal()
    try:
        if db.query(RoadmapNode).count() >= 1:
            return

        db.add_all([
            RoadmapNode(id=1, quest_id=1, unit="Basics", title="Variables"),
            RoadmapNode(id=2, quest_id=1, unit="Basics", title="Functions"),
            RoadmapNode(id=3, quest_id=1, unit="Control Flow", title="If & When"),
            RoadmapNode(id=4, quest_id=1, unit="Control Flow", title="Loops"),
            RoadmapNode(id=5, quest_id=1, unit="OOP", title="Classes & Objects"),

            Lesson(id=1, roadmap_node_id=1, title="Introduction to Variables", content="Learn what variables are and how to declare them.", xp_reward=5),
            Lesson(id=2, roadmap_node_id=1, title="val vs var", content="Understand mutable and immutable variables.", xp_reward=5),
            Lesson(id=3, roadmap_node_id=1, title="Variable Practice", content="Solve a few practice examples.", xp_reward=10),
            Lesson(id=4, roadmap_node_id=2, title="Creating Functions", content="Learn how to declare functions.", xp_reward=10),
            Lesson(id=5, roadmap_node_id=2, title="Function Parameters", content="Understand parameters and return types.", xp_reward=10),
            Lesson(id=6, roadmap_node_id=5, title="Classes", content="Learn Kotlin classes.", xp_reward=15),
            Lesson(id=7, roadmap_node_id=5, title="Objects", content="Understand object creation.", xp_reward=15),
            Lesson(id=8, roadmap_node_id=5, title="Constructors", content="Primary and secondary constructors.", xp_reward=20),
            Lesson(id=9, roadmap_node_id=3, title="if / else", content="Run different code depending on a condition. In Kotlin, if is an expression, so it can return a value.", xp_reward=10),
            Lesson(id=10, roadmap_node_id=3, title="when", content="Use when to choose between many cases, like a cleaner switch statement.", xp_reward=10),
            Lesson(id=11, roadmap_node_id=4, title="for loops", content="Repeat code for each item in a range or collection, like for (i in 1..5).", xp_reward=15),
            Lesson(id=12, roadmap_node_id=4, title="while loops", content="Repeat code as long as a condition stays true.", xp_reward=15),
        ])
        db.commit()
    finally:
        db.close()