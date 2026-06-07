import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/tour",
});

API.interceptors.request.use(
  (config) => {

    const token = localStorage.getItem("token");

    const publicUrls = [
      "/auth/login",
      "/auth/register"
    ];

    const isPublic =
      publicUrls.some(url =>
        config.url?.includes(url)
      );

    if (token && !isPublic) {

      config.headers.Authorization =
        `Bearer ${token}`;
    }

    return config;
  },
  (error) => Promise.reject(error)
);

export default API;