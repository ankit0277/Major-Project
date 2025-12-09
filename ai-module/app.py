from flask import Flask, request, jsonify
from flask_cors import CORS
from chatbot.chatbot_service import ChatbotService
from recommendation.recommendation_service import RecommendationService
from plagiarism.plagiarism_checker import PlagiarismChecker
from analytics.performance_analyzer import PerformanceAnalyzer

app = Flask(__name__)
CORS(app)

chatbot_service = ChatbotService()
recommendation_service = RecommendationService()
plagiarism_checker = PlagiarismChecker()
performance_analyzer = PerformanceAnalyzer()

@app.route('/api/ai/chatbot', methods=['POST'])
def chatbot():
    data = request.json
    question = data.get('question')
    response = chatbot_service.get_response(question)
    return jsonify({'response': response})

@app.route('/api/ai/recommend', methods=['POST'])
def recommend():
    data = request.json
    student_id = data.get('student_id')
    recommendations = recommendation_service.get_recommendations(student_id)
    return jsonify({'recommendations': recommendations})

@app.route('/api/ai/plagiarism', methods=['POST'])
def check_plagiarism():
    data = request.json
    text = data.get('text')
    result = plagiarism_checker.check(text)
    return jsonify(result)

@app.route('/api/ai/analyze-performance', methods=['POST'])
def analyze_performance():
    data = request.json
    student_id = data.get('student_id')
    analysis = performance_analyzer.analyze(student_id)
    return jsonify(analysis)

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
