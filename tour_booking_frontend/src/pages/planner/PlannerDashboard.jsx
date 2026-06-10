import { useEffect, useState } from "react";

import PlannerNavbar from "../../components/planner/PlannerNavbar";

import { getPlannerDashboard } from "../../services/plannerService";
import Footer from "../../components/Footer";

function PlannerDashboard() {
  const [dashboard, setDashboard] = useState(null);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {
      const data = await getPlannerDashboard();

      setDashboard(data);
    } catch (error) {
      console.error(error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <>
        <PlannerNavbar />

        <div className="container mt-5">
          <h4>Loading Dashboard...</h4>
        </div>
      </>
    );
  }

  return (
    <>
      <PlannerNavbar />

      <div className="container my-5">
        <h2 className="mb-4 fw-bold">Planner Dashboard</h2>

        <div className="row">
          <div className="col-md-4 mb-4">
            <div className="card shadow text-center">
              <div className="card-body">
                <h5>My Packages</h5>

                <h2>{dashboard?.myPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-4 mb-4">
            <div className="card shadow text-center border-success">
              <div className="card-body">
                <h5>Approved</h5>

                <h2 className="text-success">{dashboard?.approvedPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-4 mb-4">
            <div className="card shadow text-center border-warning">
              <div className="card-body">
                <h5>Pending</h5>

                <h2 className="text-warning">{dashboard?.pendingPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-6 mb-4">
            <div className="card shadow text-center border-danger">
              <div className="card-body">
                <h5>Rejected</h5>

                <h2 className="text-danger">{dashboard?.rejectedPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-6 mb-4">
            <div className="card shadow text-center border-primary">
              <div className="card-body">
                <h5>Total Bookings</h5>

                <h2 className="text-primary">{dashboard?.totalBookings}</h2>
              </div>
            </div>
          </div>
        </div>
      </div>
      <Footer/>
    </>
  );
}

export default PlannerDashboard;
