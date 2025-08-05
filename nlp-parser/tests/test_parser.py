import unittest
from src.parser import parse_input

class TestParser(unittest.TestCase):
    def test_parse(self):
        task = parse_input("Remind me to submit the report by Friday 5PM")
        self.assertEqual(task.title, "Remind me to submit the report by")
        self.assertIsNotNone(task.deadline)
        self.assertEqual(task.priority, "medium")

if __name__ == "__main__":
    unittest.main()
