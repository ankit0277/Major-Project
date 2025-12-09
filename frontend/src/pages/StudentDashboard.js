import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { studentAPI } from '../services/api';

const StudentDashboard = () => {
  const { user, logout } = useAuth();
  const [courses, setCourses] = useState([]);
  const [myCourses, setMyCourses] = useState([]);
  const [activeTab, setActiveTab] = useState('all');

  useEffect(() => {
    loadCourses();
    loadMyCourses();
  }, []);

  const loadCourses = async () => {
    try {
      const response = await studentAPI.getCourses();
      setCourses(response.data);
    } catch (error) {
      console.error('Failed to load courses');
    }
  };

  const loadMyCourses = async () => {
    try {
      const response = await studentAPI.getMyCourses();
      setMyCourses(response.data);
    } catch (error) {
      console.error('Failed to load my courses');
    }
  };

  const handleEnroll = async (courseId) => {
    try {
      await studentAPI.enrollCourse(courseId);
      loadMyCourses();
      alert('Enrolled successfully!');
    } catch (error) {
      alert('Enrollment failed');
    }
  };

  return (
    <div className="min-h-screen bg-gray-100">
      <nav className="bg-white shadow-md p-4">
        <div className="container mx-auto flex justify-between items-center">
          <h1 className="text-2xl font-bold text-primary">Student Dashboard</h1>
          <div className="flex items-center gap-4">
            <span className="text-gray-700">Welcome, {user?.fullName}</span>
            <button onClick={logout} className="bg-red-500 text-white px-4 py-2 rounded hover:bg-red-600">
              Logout
            </button>
          </div>
        </div>
      </nav>

      <div className="container mx-auto p-6">
        <div className="mb-6">
          <button
            onClick={() => setActiveTab('all')}
            className={`px-6 py-2 mr-2 rounded ${activeTab === 'all' ? 'bg-primary text-white' : 'bg-white'}`}
          >
            All Courses
          </button>
          <button
            onClick={() => setActiveTab('my')}
            className={`px-6 py-2 rounded ${activeTab === 'my' ? 'bg-primary text-white' : 'bg-white'}`}
          >
            My Courses
          </button>
        </div>

        {activeTab === 'all' && (
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            {courses.map((course) => (
              <div key={course.id} className="bg-white rounded-lg shadow-md p-6">
                <h3 className="text-xl font-bold mb-2">{course.title}</h3>
                <p className="text-gray-600 mb-4">{course.description}</p>
                <p className="text-primary font-bold mb-4">${course.price}</p>
                <button
                  onClick={() => handleEnroll(course.id)}
                  className="w-full bg-secondary text-white py-2 rounded hover:bg-green-600"
                >
                  Enroll Now
                </button>
              </div>
            ))}
          </div>
        )}

        {activeTab === 'my' && (
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            {myCourses.map((enrollment) => (
              <div key={enrollment.id} className="bg-white rounded-lg shadow-md p-6">
                <h3 className="text-xl font-bold mb-2">{enrollment.course.title}</h3>
                <p className="text-gray-600 mb-4">Progress: {enrollment.progress}%</p>
                <button className="w-full bg-primary text-white py-2 rounded hover:bg-blue-600">
                  Continue Learning
                </button>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default StudentDashboard;
