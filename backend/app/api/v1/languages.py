from fastapi import APIRouter

router = APIRouter()


@router.get("/languages")
def get_languages():
    return [
        {
            "id": 1,
            "name": "Python"
        }
    ]