import { useEffect, useState } from "react";

import { toast } from "react-toastify";

import AdminNavbar from "../../components/admin/AdminNavbar";

import {
  getPendingPackages,
  approvePackage,
  rejectPackage,
} from "../../services/adminService";
import Footer from "../../components/Footer";

function PendingPackages() {
  const [packages, setPackages] = useState([]);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadPackages();
  }, []);

  const loadPackages = async () => {
    try {
      const data = await getPendingPackages();

      setPackages(data);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Packages");
    } finally {
      setLoading(false);
    }
  };

  const handleApprove = async (packageId) => {
    const confirmApprove = window.confirm("Approve this package?");

    if (!confirmApprove) return;

    try {
      await approvePackage(packageId);

      toast.success("Package Approved");

      loadPackages();
    } catch (error) {
      console.error(error);

      toast.error("Approval Failed");
    }
  };

  const handleReject = async (packageId) => {
    const confirmReject = window.confirm("Reject this package?");

    if (!confirmReject) return;

    try {
      await rejectPackage(packageId);

      toast.success("Package Rejected");

      loadPackages();
    } catch (error) {
      console.error(error);

      toast.error("Reject Failed");
    }
  };

  if (loading) {
    return (
      <>
        <AdminNavbar />

        <div className="container mt-5">
          <h4>Loading Packages...</h4>
        </div>
      </>
    );
  }

  return (
    <>
      <AdminNavbar />

      <div className="container my-5">
        <div className="mb-4">
          <h2 className="fw-bold">Pending Package Approvals</h2>
        </div>

        {packages.length === 0 ? (
          <div className="alert alert-success">No Pending Packages</div>
        ) : (
          <div className="row">
            {packages.map((pkg) => (
              <div key={pkg.id} className="col-lg-6 mb-4">
                <div className="card shadow h-100">
                  <div className="card-body">
                    <h4>{pkg.packageName}</h4>

                    <p>{pkg.description}</p>

                    <hr />

                    <p>
                      <strong>Planner:</strong> {pkg.plannerName}
                    </p>

                    <p>
                      <strong>Destination:</strong> {pkg.destinationName}
                    </p>

                    <p>
                      <strong>Duration:</strong> {pkg.durationDays}
                      Days
                    </p>

                    <p>
                      <strong>Price:</strong> ₹{pkg.price}
                    </p>

                    <p>
                      <strong>Seats:</strong> {pkg.availableSeats}/
                      {pkg.totalSeats}
                    </p>

                    <p>
                      <strong>Start:</strong> {pkg.startDate}
                    </p>

                    <p>
                      <strong>End:</strong> {pkg.endDate}
                    </p>

                    <div className="d-flex gap-2 mt-3">
                      <button
                        className="btn btn-success"
                        onClick={() => handleApprove(pkg.id)}
                      >
                        Approve
                      </button>

                      <button
                        className="btn btn-danger"
                        onClick={() => handleReject(pkg.id)}
                      >
                        Reject
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
      <Footer/>
    </>
  );
}

export default PendingPackages;
