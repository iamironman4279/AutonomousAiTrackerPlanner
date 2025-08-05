def to_json(task):
    return {
        "title": task.title,
        "deadline": task.deadline.isoformat() if task.deadline else None,
        "priority": task.priority
    }
