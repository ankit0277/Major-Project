import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export const authAPI = {
  login: (credentials) => api.post('/auth/login', credentials),
  register: (userData) => api.post('/auth/register', userData),
};

export const studentAPI = {
  getCourses: () => api.get('/student/courses'),
  enrollCourse: (courseId) => api.post(`/student/enroll/${courseId}`),
  getMyCourses: () => api.get('/student/my-courses'),
};

export const teacherAPI = {
  createCourse: (courseData) => api.post('/teacher/courses', courseData),
  getMyCourses: () => api.get('/teacher/courses'),
  updateCourse: (id, courseData) => api.put(`/teacher/courses/${id}`, courseData),
  deleteCourse: (id) => api.delete(`/teacher/courses/${id}`),
};

export const adminAPI = {
  getAllUsers: () => api.get('/admin/users'),
  toggleUserStatus: (id) => api.put(`/admin/users/${id}/toggle-status`),
  deleteUser: (id) => api.delete(`/admin/users/${id}`),
};

export default api;
