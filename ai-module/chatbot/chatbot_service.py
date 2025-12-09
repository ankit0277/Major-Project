from transformers import pipeline

class ChatbotService:
    def __init__(self):
        self.qa_pipeline = pipeline("question-answering", model="distilbert-base-cased-distilled-squad")
        self.context = """
        This is an educational platform where students can enroll in courses, 
        take tests, and track their progress. Teachers can create courses and 
        monitor student performance. The platform offers various subjects including 
        programming, mathematics, science, and more.
        """
    
    def get_response(self, question):
        try:
            result = self.qa_pipeline(question=question, context=self.context)
            return result['answer']
        except Exception as e:
            return "I'm here to help with your educational queries. Could you please rephrase your question?"
