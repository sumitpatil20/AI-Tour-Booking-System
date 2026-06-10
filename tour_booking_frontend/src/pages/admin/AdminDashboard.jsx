import { useEffect, useState } from "react";

import AdminNavbar from "../../components/admin/AdminNavbar";

import { getAdminDashboard } from "../../services/adminService";
import Footer from "../../components/Footer";

function AdminDashboard() {
  const [dashboard, setDashboard] = useState(null);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {
      const data = await getAdminDashboard();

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
        <AdminNavbar />

        <div className="container mt-5">
          <h4>Loading Dashboard...</h4>
        </div>
      </>
    );
  }

  return (
    <>
      <AdminNavbar />

      <div className="container my-5">
        <div className="mb-4">
          <h2 className="fw-bold">Admin Dashboard</h2>

          <p className="text-muted">Tour Booking System Overview</p>
        </div>

        <div className="row">
          <div className="col-md-3 mb-4">
            <div className="card shadow border-primary">
              <div className="card-body text-center">
                <h6>Customers</h6>

                <h2 className="text-primary">{dashboard?.totalCustomers}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-3 mb-4">
            <div className="card shadow border-success">
              <div className="card-body text-center">
                <h6>Planners</h6>

                <h2 className="text-success">{dashboard?.totalPlanners}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-3 mb-4">
            <div className="card shadow border-info">
              <div className="card-body text-center">
                <h6>Packages</h6>

                <h2 className="text-info">{dashboard?.totalPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-3 mb-4">
            <div className="card shadow border-warning">
              <div className="card-body text-center">
                <h6>Pending Packages</h6>

                <h2 className="text-warning">{dashboard?.pendingPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-4 mb-4">
            <div className="card shadow border-success">
              <div className="card-body text-center">
                <h6>Approved Packages</h6>

                <h2 className="text-success">{dashboard?.approvedPackages}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-4 mb-4">
            <div className="card shadow border-primary">
              <div className="card-body text-center">
                <h6>Total Bookings</h6>

                <h2 className="text-primary">{dashboard?.totalBookings}</h2>
              </div>
            </div>
          </div>

          <div className="col-md-4 mb-4">
            <div className="card shadow border-danger">
              <div className="card-body text-center">
                <h6>Total Revenue</h6>

                <h2 className="text-danger">₹{dashboard?.totalRevenue}</h2>
              </div>
            </div>
          </div>
        </div>

        <div className="card shadow mt-4">
          <div className="card-body">
            <h5 className="mb-3">Quick Summary</h5>

            <div className="row">
              <div className="col-md-6">
                <p>
                  Total Customers:
                  <strong> {dashboard?.totalCustomers}</strong>
                </p>

                <p>
                  Total Planners:
                  <strong> {dashboard?.totalPlanners}</strong>
                </p>

                <p>
                  Total Packages:
                  <strong> {dashboard?.totalPackages}</strong>
                </p>
              </div>

              <div className="col-md-6">
                <p>
                  Pending Approvals:
                  <strong> {dashboard?.pendingPackages}</strong>
                </p>

                <p>
                  Total Bookings:
                  <strong> {dashboard?.totalBookings}</strong>
                </p>

                <p>
                  Revenue:
                  <strong> ₹{dashboard?.totalRevenue}</strong>
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
      <Footer/>
    </>
  );
}

export default AdminDashboard;
