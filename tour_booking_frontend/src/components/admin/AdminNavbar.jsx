import { Link, useNavigate } from "react-router-dom";

function AdminNavbar() {
  const navigate = useNavigate();

  const logout = () => {
    localStorage.clear();

    navigate("/");
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark">
      <div className="container">
        <Link className="navbar-brand" to="/admin/dashboard">
          Admin Panel
        </Link>

        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#adminNav"
        >
          <span className="navbar-toggler-icon" />
        </button>

        <div className="collapse navbar-collapse" id="adminNav">
          <ul className="navbar-nav ms-auto">
            <li className="nav-item">
              <Link className="nav-link" to="/admin/dashboard">
                Dashboard
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/admin/packages/pending">
                Approvals
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/admin/destinations">
                Destinations
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/admin/notifications">
                Notifications
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/admin/messages">
                Messages
              </Link>
            </li>

            <li className="nav-item">
              <button className="btn btn-danger btn-sm ms-2" onClick={logout}>
                Logout
              </button>
            </li>
          </ul>
        </div>
      </div>
    </nav>
  );
}

export default AdminNavbar;
