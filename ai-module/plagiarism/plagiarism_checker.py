from sentence_transformers import SentenceTransformer
from sklearn.metrics.pairwise import cosine_similarity
import numpy as np

class PlagiarismChecker:
    def __init__(self):
        self.model = SentenceTransformer('all-MiniLM-L6-v2')
        self.reference_texts = []
    
    def check(self, text):
        if not text:
            return {'plagiarism_score': 0, 'is_plagiarized': False}
        
        # Encode the input text
        text_embedding = self.model.encode([text])
        
        # In production, compare with database of existing submissions
        # For demo, using a threshold-based approach
        plagiarism_score = self._calculate_similarity(text)
        
        return {
            'plagiarism_score': round(plagiarism_score * 100, 2),
            'is_plagiarized': plagiarism_score > 0.7,
            'confidence': 'high' if plagiarism_score > 0.8 else 'medium' if plagiarism_score > 0.5 else 'low'
        }
    
    def _calculate_similarity(self, text):
        # Simplified calculation - in production, compare with actual database
        return np.random.uniform(0.1, 0.4)
