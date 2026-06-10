import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

import { toast } from "react-toastify";

import { registerUser } from "../../services/authService";
import {
  FaUser,
  FaEnvelope,
  FaPhoneAlt,
  FaLock,
  FaPlaneDeparture,
} from "react-icons/fa";

function Register() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    fullName: "",
    email: "",
    mobile: "",
    password: "",
    userRole: "CUSTOMER",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const validateForm = () => {
    if (!formData.fullName.trim()) {
      toast.error("Full Name is required");
      return false;
    }

    if (!formData.email.trim()) {
      toast.error("Email is required");
      return false;
    }

    if (!formData.mobile.trim()) {
      toast.error("Mobile Number is required");
      return false;
    }

    if (formData.mobile.length !== 10) {
      toast.error("Mobile Number must be 10 digits");
      return false;
    }

    if (!formData.password.trim()) {
      toast.error("Password is required");
      return false;
    }

    if (formData.password.length < 6) {
      toast.error("Password must be at least 6 characters");
      return false;
    }

    return true;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!validateForm()) {
      return;
    }

    try {
      const response = await registerUser(formData);

      toast.success(response.message || "Registration Successful");

      setTimeout(() => {
        navigate("/");
      }, 1500);
    } catch (error) {
      console.error(error);

      toast.error(error.response?.data?.message || "Registration Failed");
    }
  };

  return (
    <div className="register-page">
      <div className="container">
        <div className="row min-vh-100 align-items-center">
          {/* Left Section */}
          <div className="col-lg-6 d-none d-lg-block">
            <div className="register-info">
              <FaPlaneDeparture className="brand-icon" />

              <h1>Start Your Journey</h1>

              <p>
                Join our AI-powered travel platform and discover personalized
                tour recommendations, seamless bookings, and unforgettable
                adventures.
              </p>
            </div>
          </div>

          {/* Right Section */}
          <div className="col-lg-6">
            <div className="register-card">
              <h2 className="text-center mb-4">Create Account</h2>

              <form onSubmit={handleSubmit}>
                <div className="input-group mb-3">
                  <span className="input-group-text">
                    <FaUser />
                  </span>

                  <input
                    type="text"
                    className="form-control"
                    name="fullName"
                    value={formData.fullName}
                    onChange={handleChange}
                    placeholder="Full Name"
                  />
                </div>

                <div className="input-group mb-3">
                  <span className="input-group-text">
                    <FaEnvelope />
                  </span>

                  <input
                    type="email"
                    className="form-control"
                    name="email"
                    value={formData.email}
                    onChange={handleChange}
                    placeholder="Email Address"
                  />
                </div>

                <div className="input-group mb-3">
                  <span className="input-group-text">
                    <FaPhoneAlt />
                  </span>

                  <input
                    type="text"
                    className="form-control"
                    name="mobile"
                    value={formData.mobile}
                    onChange={handleChange}
                    placeholder="Mobile Number"
                  />
                </div>

                <div className="input-group mb-3">
                  <span className="input-group-text">
                    <FaLock />
                  </span>

                  <input
                    type="password"
                    className="form-control"
                    name="password"
                    value={formData.password}
                    onChange={handleChange}
                    placeholder="Password"
                  />
                </div>

                <div className="mb-4">
                  <label className="form-label">Register As</label>

                  <select
                    className="form-select"
                    name="userRole"
                    value={formData.userRole}
                    onChange={handleChange}
                  >
                    <option value="CUSTOMER">Customer</option>

                    <option value="PLANNER">Planner</option>
                  </select>
                </div>

                <button type="submit" className="btn register-btn w-100">
                  Create Account
                </button>
              </form>

              <p className="text-center mt-4 mb-0">
                Already have an account?
                <Link to="/login" className="login-link">
                  Login
                </Link>
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Register;
