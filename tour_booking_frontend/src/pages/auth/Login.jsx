import { useState, useContext } from "react";
import { Link, useNavigate } from "react-router-dom";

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

      const response =
        await loginUser(formData);

      login(
        response.token,
        response.role
      );

      toast.success(response.message);

      if (response.role === "ADMIN") {

        navigate("/admin/dashboard");

      } else if (
        response.role === "PLANNER"
      ) {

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

    <div className="container">

      <div className="row vh-100 justify-content-center align-items-center">

        <div className="col-md-5">

          <div className="card shadow p-4">

            <h2 className="text-center mb-4">
              Login
            </h2>

            <form onSubmit={handleSubmit}>

              <div className="mb-3">

                <label>
                  Email
                </label>

                <input
                  type="email"
                  name="email"
                  className="form-control"
                  value={formData.email}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="mb-3">

                <label>
                  Password
                </label>

                <input
                  type="password"
                  name="password"
                  className="form-control"
                  value={formData.password}
                  onChange={handleChange}
                  required
                />
              </div>

              <button
                type="submit"
                className="btn btn-primary w-100"
              >
                Login
              </button>

            </form>

            <p className="text-center mt-3">

              New User ?

              <Link
                to="/register"
                className="ms-2"
              >
                Register
              </Link>

            </p>

          </div>

        </div>

      </div>

    </div>
  );
}

export default Login;