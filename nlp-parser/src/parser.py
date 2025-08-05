import spacy
from datetime import datetime
from models import Task

nlp = spacy.load("en_core_web_sm")

def parse_input(text):
    doc = nlp(text)
    title = " ".join([token.text for token in doc if not token.ent_type_])
    deadline = None
    priority = "medium"  # Default

    for ent in doc.ents:
        if ent.label_ == "DATE":
            deadline = datetime.strptime(ent.text, "%A %I%p")  # Simplified; improve parsing
        if "high" in ent.text.lower():
            priority = "high"

    return Task(title.strip(), deadline, priority)
