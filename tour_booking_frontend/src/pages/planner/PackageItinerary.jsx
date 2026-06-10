import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";

import { toast } from "react-toastify";

import PlannerNavbar from "../../components/planner/PlannerNavbar";

import {
  addItinerary,
  getItinerary,
  updateItinerary,
  deleteItinerary,
} from "../../services/itineraryService";

import { getPackageById } from "../../services/plannerService";
import Footer from "../../components/Footer";

function PackageItinerary() {
  const { id } = useParams();

  const [itineraries, setItineraries] = useState([]);

  const [durationDays, setDurationDays] = useState(0);

  const [editingId, setEditingId] = useState(null);

  const [formData, setFormData] = useState({
    dayNo: "",
    title: "",
    description: "",
  });

  useEffect(() => {
    loadPackage();

    loadItinerary();
  }, []);

  const loadPackage = async () => {
    try {
      const packageData = await getPackageById(id);

      setDurationDays(packageData.durationDays);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Package");
    }
  };

  const loadItinerary = async () => {
    try {
      const data = await getItinerary(id);

      setItineraries(data);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Itinerary");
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
      dayNo: "",
      title: "",
      description: "",
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      if (editingId) {
        await updateItinerary(editingId, formData);

        toast.success("Itinerary Updated");
      } else {
        await addItinerary(id, formData);

        toast.success("Itinerary Added");
      }

      resetForm();

      loadItinerary();
    } catch (error) {
      console.error(error);

      toast.error("Operation Failed");
    }
  };

  const handleEdit = (item) => {
    setEditingId(item.id);

    setFormData({
      dayNo: item.dayNo,

      title: item.title,

      description: item.description,
    });
  };

  const handleDelete = async (itineraryId) => {
    const confirmDelete = window.confirm("Delete Itinerary ?");

    if (!confirmDelete) return;

    try {
      await deleteItinerary(itineraryId);

      toast.success("Deleted Successfully");

      loadItinerary();
    } catch (error) {
      toast.error("Delete Failed");
    }
  };

  return (
    <>
      <PlannerNavbar />

      <div className="container my-5">
        <div className="card shadow mb-4">
          <div className="card-body">
            <h2 className="mb-4">Package Itinerary</h2>

            <form onSubmit={handleSubmit}>
              <div className="mb-3">
                <label className="form-label">Day</label>

                <select
                  className="form-select"
                  name="dayNo"
                  value={formData.dayNo}
                  onChange={handleChange}
                  required
                >
                  <option value="">Select Day</option>

                  {Array.from({
                    length: durationDays,
                  }).map((_, index) => (
                    <option key={index + 1} value={index + 1}>
                      Day {index + 1}
                    </option>
                  ))}
                </select>
              </div>

              <div className="mb-3">
                <label className="form-label">Title</label>

                <input
                  type="text"
                  name="title"
                  className="form-control"
                  value={formData.title}
                  onChange={handleChange}
                  required
                />
              </div>

              <div className="mb-3">
                <label className="form-label">Description</label>

                <textarea
                  rows="4"
                  name="description"
                  className="form-control"
                  value={formData.description}
                  onChange={handleChange}
                  required
                />
              </div>

              <button
                className={editingId ? "btn btn-warning" : "btn btn-primary"}
              >
                {editingId ? "Update Itinerary" : "Add Itinerary"}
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
          {itineraries.map((item) => (
            <div key={item.id} className="col-md-6 mb-4">
              <div className="card shadow-sm h-100">
                <div className="card-body">
                  <h5>Day {item.dayNo}</h5>

                  <h6>{item.title}</h6>

                  <p>{item.description}</p>

                  <button
                    className="btn btn-warning btn-sm me-2"
                    onClick={() => handleEdit(item)}
                  >
                    Edit
                  </button>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() => handleDelete(item.id)}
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

export default PackageItinerary;
