import { useState, useContext } from "react";
import { Link, useNavigate } from "react-router-dom";
import { FaEnvelope, FaLock, FaPlaneDeparture } from "react-icons/fa";

import { toast } from "react-toastify";
import { loginUser } from "../../services/authService";
import { AuthContext } from "../../context/AuthContext";

function Login() {
  const navigate = useNavigate();

  const { login } = useContext(AuthContext);

  const [formData, setFormData] = useState({
    email: "",
    password: ""
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const response = await loginUser(formData);

      login(response.token, response.role);

      toast.success(response.message);

      if (response.role === "ADMIN") {
        navigate("/admin/dashboard");
      } else if (response.role === "PLANNER") {
        navigate("/planner/dashboard");
      } else {
        navigate("/home");
      }
    } catch (error) {
      toast.error(
        error.response?.data?.message ||
        "Login Failed"
      );
    }
  };

  return (
    <div className="login-page">

      <div className="container">

        <div className="row min-vh-100 align-items-center">

          {/* Left Side */}
          <div className="col-lg-6 d-none d-lg-block">

            <div className="login-info">

              <FaPlaneDeparture
                className="brand-icon"
              />

              <h1>
                AI Tour Booking System
              </h1>

              <p>
                Discover destinations,
                plan smarter journeys,
                and create unforgettable
                travel experiences with AI.
              </p>

            </div>

          </div>

          {/* Right Side */}
          <div className="col-lg-6">

            <div className="login-card">

              <h2 className="text-center mb-4">
                Welcome Back
              </h2>

              <form onSubmit={handleSubmit}>

                <div className="input-group mb-3">

                  <span className="input-group-text">
                    <FaEnvelope />
                  </span>

                  <input
                    type="email"
                    name="email"
                    className="form-control"
                    placeholder="Enter Email"
                    value={formData.email}
                    onChange={handleChange}
                    required
                  />

                </div>

                <div className="input-group mb-4">

                  <span className="input-group-text">
                    <FaLock />
                  </span>

                  <input
                    type="password"
                    name="password"
                    className="form-control"
                    placeholder="Enter Password"
                    value={formData.password}
                    onChange={handleChange}
                    required
                  />

                </div>

                <button
                  type="submit"
                  className="btn login-btn w-100"
                >
                  Login
                </button>

              </form>

              <p className="text-center mt-4">

                New User?

                <Link
                  to="/register"
                  className="register-link"
                >
                  Register
                </Link>

              </p>

            </div>

          </div>

        </div>

      </div>

    </div>
  );
}

export default Login;