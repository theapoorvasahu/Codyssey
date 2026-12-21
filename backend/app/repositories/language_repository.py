from sqlalchemy.orm import Session

from app.models.language import Language


class LanguageRepository:

    def __init__(self, db: Session):
        self.db = db

    def get_all_languages(self):
        return self.db.query(Language).all()