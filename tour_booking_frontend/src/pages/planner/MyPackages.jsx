import { useEffect, useState } from "react";

import { Link } from "react-router-dom";

import { toast } from "react-toastify";

import PlannerNavbar from "../../components/planner/PlannerNavbar";

import { getMyPackages, deletePackage } from "../../services/plannerService";
import Footer from "../../components/Footer";

function MyPackages() {
  const [packages, setPackages] = useState([]);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadPackages();
  }, []);

  const loadPackages = async () => {
    try {
      const data = await getMyPackages();

      setPackages(data);
    } catch (error) {
      console.error(error);
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (packageId) => {
    const confirmDelete = window.confirm("Delete Package?");

    if (!confirmDelete) return;

    try {
      await deletePackage(packageId);

      toast.success("Package Deleted");

      loadPackages();
    } catch (error) {
      toast.error("Delete Failed");
    }
  };

  const getBadge = (status) => {
    switch (status) {
      case "APPROVED":
        return <span className="badge bg-success">Approved</span>;

      case "REJECTED":
        return <span className="badge bg-danger">Rejected</span>;

      default:
        return <span className="badge bg-warning text-dark">Pending</span>;
    }
  };

  if (loading) {
    return (
      <>
        <PlannerNavbar />

        <div className="container mt-5">
          <h4>Loading Packages...</h4>
        </div>
      </>
    );
  }

  return (
    <>
      <PlannerNavbar />

      <div className="container my-5">
        <div className="d-flex justify-content-between align-items-center mb-4">
          <h2>My Packages</h2>

          <Link to="/planner/packages/create" className="btn btn-primary">
            Create Package
          </Link>
        </div>

        <div className="table-responsive">
          <table className="table table-bordered table-hover">
            <thead className="table-dark">
              <tr>
                <th>ID</th>

                <th>Package</th>

                <th>Destination</th>

                <th>Price</th>

                <th>Seats</th>

                <th>Status</th>

                <th>Actions</th>
              </tr>
            </thead>

            <tbody>
              {packages.map((pkg) => (
                <tr key={pkg.id}>
                  <td>{pkg.id}</td>

                  <td>{pkg.packageName}</td>

                  <td>{pkg.destinationName}</td>

                  <td>₹{pkg.price}</td>

                  <td>
                    {pkg.availableSeats}/{pkg.totalSeats}
                  </td>

                  <td>{getBadge(pkg.status)}</td>

                  <td>
                    <div className="d-flex gap-2 flex-wrap">
                      <Link
                        to={`/planner/packages/edit/${pkg.id}`}
                        className="btn btn-sm btn-warning"
                      >
                        Edit
                      </Link>

                      <Link
                        to={`/planner/packages/${pkg.id}/itinerary`}
                        className="btn btn-sm btn-info"
                      >
                        Itinerary
                      </Link>

                      <Link
                        to={`/planner/packages/${pkg.id}/images`}
                        className="btn btn-sm btn-secondary"
                      >
                        Images
                      </Link>

                      <button
                        className="btn btn-sm btn-danger"
                        onClick={() => handleDelete(pkg.id)}
                      >
                        Delete
                      </button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
      <Footer/>
    </>
  );
}

export default MyPackages;
