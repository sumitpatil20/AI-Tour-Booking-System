import { useEffect, useState } from "react";

import { toast } from "react-toastify";

import AdminNavbar from "../../components/admin/AdminNavbar";

import {
  getDestinations,
  createDestination,
  updateDestination,
  deleteDestination,
} from "../../services/adminService";
import Footer from "../../components/Footer";

function ManageDestinations() {
  const [destinations, setDestinations] = useState([]);

  const [editingId, setEditingId] = useState(null);

  const [formData, setFormData] = useState({
    destinationName: "",
    country: "",
    state: "",
    city: "",
    description: "",
    bestSeason: "",
  });

  useEffect(() => {
    loadDestinations();
  }, []);

  const loadDestinations = async () => {
    try {
      const data = await getDestinations();

      setDestinations(data);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Destinations");
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,

      [e.target.name]: e.target.value,
    });
  };

  const resetForm = () => {
    setEditingId(null);

    setFormData({
      destinationName: "",
      country: "",
      state: "",
      city: "",
      description: "",
      bestSeason: "",
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      if (editingId) {
        await updateDestination(editingId, formData);

        toast.success("Destination Updated");
      } else {
        await createDestination(formData);

        toast.success("Destination Added");
      }

      resetForm();

      loadDestinations();
    } catch (error) {
      console.error(error);

      toast.error("Operation Failed");
    }
  };

  const handleEdit = (destination) => {
    setEditingId(destination.id);

    setFormData({
      destinationName: destination.destinationName,

      country: destination.country,

      state: destination.state,

      city: destination.city,

      description: destination.description,

      bestSeason: destination.bestSeason,
    });
  };

  const handleDelete = async (destinationId) => {
    const confirmDelete = window.confirm("Delete Destination?");

    if (!confirmDelete) return;

    try {
      await deleteDestination(destinationId);

      toast.success("Destination Deleted");

      loadDestinations();
    } catch (error) {
      toast.error("Delete Failed");
    }
  };

  return (
    <>
      <AdminNavbar />

      <div className="container my-5">
        <h2 className="mb-4">Manage Destinations</h2>

        <div className="card shadow mb-5">
          <div className="card-body">
            <form onSubmit={handleSubmit}>
              <div className="row">
                <div className="col-md-6 mb-3">
                  <label>Destination Name</label>

                  <input
                    type="text"
                    name="destinationName"
                    className="form-control"
                    value={formData.destinationName}
                    onChange={handleChange}
                    required
                  />
                </div>

                <div className="col-md-6 mb-3">
                  <label>Country</label>

                  <input
                    type="text"
                    name="country"
                    className="form-control"
                    value={formData.country}
                    onChange={handleChange}
                    required
                  />
                </div>
              </div>

              <div className="row">
                <div className="col-md-6 mb-3">
                  <label>State</label>

                  <input
                    type="text"
                    name="state"
                    className="form-control"
                    value={formData.state}
                    onChange={handleChange}
                    required
                  />
                </div>

                <div className="col-md-6 mb-3">
                  <label>City</label>

                  <input
                    type="text"
                    name="city"
                    className="form-control"
                    value={formData.city}
                    onChange={handleChange}
                    required
                  />
                </div>
              </div>

              <div className="mb-3">
                <label>Description</label>

                <textarea
                  rows="3"
                  name="description"
                  className="form-control"
                  value={formData.description}
                  onChange={handleChange}
                />
              </div>

              <div className="mb-3">
                <label>Best Season</label>

                <input
                  type="text"
                  name="bestSeason"
                  className="form-control"
                  value={formData.bestSeason}
                  onChange={handleChange}
                />
              </div>

              <button
                className={editingId ? "btn btn-warning" : "btn btn-primary"}
              >
                {editingId ? "Update Destination" : "Add Destination"}
              </button>

              {editingId && (
                <button
                  type="button"
                  className="btn btn-secondary ms-2"
                  onClick={resetForm}
                >
                  Cancel
                </button>
              )}
            </form>
          </div>
        </div>

        <div className="row">
          {destinations.map((destination) => (
            <div key={destination.id} className="col-md-6 mb-4">
              <div className="card shadow-sm h-100">
                <div className="card-body">
                  <h5>{destination.destinationName}</h5>

                  <p>
                    {destination.city}, {destination.state},{" "}
                    {destination.country}
                  </p>

                  <p>{destination.description}</p>

                  <p>
                    <strong>Best Season:</strong> {destination.bestSeason}
                  </p>

                  <button
                    className="btn btn-warning btn-sm me-2"
                    onClick={() => handleEdit(destination)}
                  >
                    Edit
                  </button>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() => handleDelete(destination.id)}
                  >
                    Delete
                  </button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
      <Footer/>
    </>
  );
}

export default ManageDestinations;
