import axios from "axios";
import { getToken, logout } from "../utils/auth";

/**
 * Central Axios instance
 * Used for: Register, Login, Dashboard, CRUD APIs
 */
const api = axios.create({
  baseURL: "http://localhost:8080",
  headers: {
    "Content-Type": "application/json",
  },
});

/**
 * REQUEST INTERCEPTOR
 * - Attach JWT automatically
 * - Skip token for public endpoints
 */
api.interceptors.request.use(
  (config) => {
    const isPublicEndpoint =
      config.url.startsWith("/auth/login") ||
      config.url.startsWith("/auth/register");

    if (!isPublicEndpoint) {
      const token = getToken();
      if (token) {
        config.headers.Authorization = `Bearer ${token}`;
      }
    }

    return config;
  },
  (error) => Promise.reject(error)
);

/**
 * RESPONSE INTERCEPTOR
 * - Auto logout on 401
 * - Redirect to login
 */
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
      logout();
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

export default api;
