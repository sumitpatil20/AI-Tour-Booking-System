import { useState } from "react";

import { toast } from "react-toastify";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import { generateTripPlan } from "../../services/aiPlannerService";

function AIPlanner() {
  const [formData, setFormData] = useState({
    destination: "",
    days: "",
    budget: "",
    interests: "",
  });

  const [loading, setLoading] = useState(false);

  const [response, setResponse] = useState("");

  const handleChange = (e) => {
    setFormData({
      ...formData,

      [e.target.name]: e.target.value,
    });
  };

  const validateForm = () => {
    if (!formData.destination) {
      toast.error("Destination is required");

      return false;
    }

    if (!formData.days || formData.days <= 0) {
      toast.error("Days must be greater than 0");

      return false;
    }

    if (!formData.budget || formData.budget <= 0) {
      toast.error("Budget must be greater than 0");

      return false;
    }

    return true;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!validateForm()) {
      return;
    }

    try {
      setLoading(true);

      const result = await generateTripPlan({
        destination: formData.destination,

        days: Number(formData.days),

        budget: Number(formData.budget),

        interests: formData.interests,
      });

      setResponse(result.plan);

      toast.success("Trip Plan Generated");
    } catch (error) {
      console.error(error);

      toast.error(error.response?.data?.message || "Failed To Generate Plan");
    } finally {
      setLoading(false);
    }
  };

  return (
    <>
      <Navbar />

      <div className="container my-5">
        <div className="row justify-content-center">
          <div className="col-lg-8">
            <div className="card shadow">
              <div className="card-body">
                <h2 className="text-center mb-4">AI Travel Planner</h2>

                <form onSubmit={handleSubmit}>
                  <div className="mb-3">
                    <label>Destination</label>

                    <input
                      type="text"
                      className="form-control"
                      name="destination"
                      value={formData.destination}
                      onChange={handleChange}
                    />
                  </div>

                  <div className="mb-3">
                    <label>Number Of Days</label>

                    <input
                      type="number"
                      className="form-control"
                      name="days"
                      value={formData.days}
                      onChange={handleChange}
                    />
                  </div>

                  <div className="mb-3">
                    <label>Budget</label>

                    <input
                      type="number"
                      className="form-control"
                      name="budget"
                      value={formData.budget}
                      onChange={handleChange}
                    />
                  </div>

                  <div className="mb-3">
                    <label>Interests</label>

                    <textarea
                      rows="4"
                      className="form-control"
                      name="interests"
                      value={formData.interests}
                      onChange={handleChange}
                    ></textarea>
                  </div>

                  <button
                    type="submit"
                    className="btn btn-primary w-100"
                    disabled={loading}
                  >
                    {loading ? "Generating..." : "Generate Plan"}
                  </button>
                </form>
              </div>
            </div>

            {response && (
              <div className="card shadow mt-4">
                <div className="card-body">
                  <h3>AI Generated Plan</h3>

                  <hr />

                  <pre
                    style={{
                      whiteSpace: "pre-wrap",
                      fontFamily: "inherit",
                    }}
                  >
                    {response}
                  </pre>
                </div>
              </div>
            )}
          </div>
        </div>
      </div>

      <Footer />
    </>
  );
}

export default AIPlanner;
