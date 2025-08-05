from dataclasses import dataclass
from datetime import datetime

@dataclass
class Task:
    title: str
    deadline: datetime
    priority: str
