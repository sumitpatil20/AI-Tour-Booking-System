import { useEffect, useState } from "react";

import { useNavigate, useParams } from "react-router-dom";

import { toast } from "react-toastify";

import PlannerNavbar from "../../components/planner/PlannerNavbar";

import { getPackageById, updatePackage } from "../../services/plannerService";

import { getAllDestinations } from "../../services/destinationService";

import Footer from "../../components/Footer"
function EditPackage() {
  const { id } = useParams();

  const navigate = useNavigate();

  const [destinations, setDestinations] = useState([]);

  const [formData, setFormData] = useState({
    packageName: "",

    description: "",

    durationDays: "",

    price: "",

    startDate: "",

    endDate: "",

    totalSeats: "",

    destinationId: "",
  });

  useEffect(() => {
    loadPackage();

    loadDestinations();
  }, []);

  const loadDestinations = async () => {
    try {
      const data = await getAllDestinations();

      setDestinations(data);
    } catch (error) {
      console.error(error);
    }
  };

  const loadPackage = async () => {
    try {
      const data = await getPackageById(id);

      setFormData({
        packageName: data.packageName,

        description: data.description,

        durationDays: data.durationDays,

        price: data.price,

        startDate: data.startDate,

        endDate: data.endDate,

        totalSeats: data.totalSeats,

        destinationId: data.destinationId,
      });
    } catch (error) {
      console.error(error);

      toast.error("Failed To Load Package");
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,

      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const payload = {
        packageName: formData.packageName,

        description: formData.description,

        durationDays: Number(formData.durationDays),

        price: Number(formData.price),

        startDate: formData.startDate,

        endDate: formData.endDate,

        totalSeats: Number(formData.totalSeats),

        destinationId: Number(formData.destinationId),
      };

      await updatePackage(id, payload);

      toast.success("Package Updated Successfully");

      navigate("/planner/packages");
    } catch (error) {
      console.error(error);

      toast.error(error.response?.data?.message || "Update Failed");
    }
  };

  return (
    <>
      <PlannerNavbar />

      <div className="container my-5">
        <div className="row justify-content-center">
          <div className="col-lg-8">
            <div className="card shadow">
              <div className="card-body">
                <h2 className="mb-4">Edit Package</h2>

                <form onSubmit={handleSubmit}>
                  <div className="mb-3">
                    <label>Package Name</label>

                    <input
                      type="text"
                      className="form-control"
                      name="packageName"
                      value={formData.packageName}
                      onChange={handleChange}
                      required
                    />
                  </div>

                  <div className="mb-3">
                    <label>Description</label>

                    <textarea
                      rows="4"
                      className="form-control"
                      name="description"
                      value={formData.description}
                      onChange={handleChange}
                      required
                    />
                  </div>

                  <div className="row">
                    <div className="col-md-6 mb-3">
                      <label>Duration Days</label>

                      <input
                        type="number"
                        className="form-control"
                        name="durationDays"
                        value={formData.durationDays}
                        onChange={handleChange}
                        required
                      />
                    </div>

                    <div className="col-md-6 mb-3">
                      <label>Price</label>

                      <input
                        type="number"
                        className="form-control"
                        name="price"
                        value={formData.price}
                        onChange={handleChange}
                        required
                      />
                    </div>
                  </div>

                  <div className="row">
                    <div className="col-md-6 mb-3">
                      <label>Start Date</label>

                      <input
                        type="date"
                        className="form-control"
                        name="startDate"
                        value={formData.startDate}
                        onChange={handleChange}
                        required
                      />
                    </div>

                    <div className="col-md-6 mb-3">
                      <label>End Date</label>

                      <input
                        type="date"
                        className="form-control"
                        name="endDate"
                        value={formData.endDate}
                        onChange={handleChange}
                        required
                      />
                    </div>
                  </div>

                  <div className="row">
                    <div className="col-md-6 mb-3">
                      <label>Total Seats</label>

                      <input
                        type="number"
                        className="form-control"
                        name="totalSeats"
                        value={formData.totalSeats}
                        onChange={handleChange}
                        required
                      />
                    </div>

                    <div className="col-md-6 mb-3">
                      <label>Destination</label>

                      <select
                        className="form-select"
                        name="destinationId"
                        value={formData.destinationId}
                        onChange={handleChange}
                        required
                      >
                        <option value="">Select Destination</option>

                        {destinations.map((destination) => (
                          <option key={destination.id} value={destination.id}>
                            {destination.destinationName}
                          </option>
                        ))}
                      </select>
                    </div>
                  </div>

                  <button type="submit" className="btn btn-warning">
                    Update Package
                  </button>
                </form>
              </div>
            </div>
          </div>
        </div>
      </div>
      <Footer/>
    </>
  );
}

export default EditPackage;
