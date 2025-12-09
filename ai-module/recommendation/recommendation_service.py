import numpy as np
from sklearn.metrics.pairwise import cosine_similarity

class RecommendationService:
    def __init__(self):
        self.courses = []
        self.student_preferences = {}
    
    def get_recommendations(self, student_id):
        # Collaborative filtering based recommendation
        # This is a simplified version - in production, use actual user data
        recommended_courses = [
            {
                'id': 1,
                'title': 'Advanced Python Programming',
                'score': 0.95,
                'reason': 'Based on your interest in programming'
            },
            {
                'id': 2,
                'title': 'Data Science Fundamentals',
                'score': 0.88,
                'reason': 'Popular among similar students'
            },
            {
                'id': 3,
                'title': 'Machine Learning Basics',
                'score': 0.82,
                'reason': 'Matches your learning path'
            }
        ]
        return recommended_courses
    
    def calculate_similarity(self, student_vector, course_vector):
        return cosine_similarity([student_vector], [course_vector])[0][0]
