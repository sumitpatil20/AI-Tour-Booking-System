import { Link, useNavigate } from "react-router-dom";

function PlannerNavbar() {
  const navigate = useNavigate();

  const logout = () => {
    localStorage.clear();

    navigate("/");
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-primary">
      <div className="container">
        <Link className="navbar-brand" to="/planner/dashboard">
          Planner Portal
        </Link>

        <button
          className="navbar-toggler"
          data-bs-toggle="collapse"
          data-bs-target="#plannerNav"
        >
          <span className="navbar-toggler-icon"></span>
        </button>

        <div className="collapse navbar-collapse" id="plannerNav">
          <ul className="navbar-nav ms-auto">
            <li className="nav-item">
              <Link className="nav-link" to="/planner/dashboard">
                Dashboard
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/planner/packages">
                My Packages
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/planner/packages/create">
                Create Package
              </Link>
            </li>
            <li className="nav-item">
              <Link className="nav-link" to="/planner/bookings">
                Bookings
              </Link>
            </li>

            <li className="nav-item">
              <button className="btn btn-light btn-sm" onClick={logout}>
                Logout
              </button>
            </li>
          </ul>
        </div>
      </div>
    </nav>
  );
}

export default PlannerNavbar;
