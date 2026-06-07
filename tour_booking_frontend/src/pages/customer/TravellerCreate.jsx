import { useState } from "react";
import { useParams, useNavigate, useLocation } from "react-router-dom";

import { toast } from "react-toastify";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import { addTraveller } from "../../services/travellerService";

function TravellerCreate() {
  const { bookingId } = useParams();

  const navigate = useNavigate();

  const { state } = useLocation();

  const travellerCount = state?.travellerCount || 1;

  const [travellers, setTravellers] = useState(
    Array.from({ length: travellerCount }, () => ({
      travellerName: "",
      age: "",
      gender: "",
    })),
  );

  const handleChange = (index, field, value) => {
    const updated = [...travellers];

    updated[index][field] = value;

    setTravellers(updated);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      for (const traveller of travellers) {
        await addTraveller(bookingId, traveller);
      }

      toast.success("All Travellers Added Successfully");

      navigate(`/payment/${bookingId}`);
    } catch (error) {
      console.error(error);

      toast.error("Failed To Add Travellers");
    }
  };

  return (
    <>
      <Navbar />

      <div className="container my-5">
        <h2 className="text-center mb-4">Traveller Details</h2>

        <form onSubmit={handleSubmit}>
          {travellers.map((traveller, index) => (
            <div key={index} className="card shadow mb-4">
              <div className="card-body">
                <h5>Traveller {index + 1}</h5>

                <div className="mb-3">
                  <label>Name</label>

                  <input
                    type="text"
                    className="form-control"
                    value={traveller.travellerName}
                    onChange={(e) =>
                      handleChange(index, "travellerName", e.target.value)
                    }
                    required
                  />
                </div>

                <div className="mb-3">
                  <label>Age</label>

                  <input
                    type="number"
                    className="form-control"
                    value={traveller.age}
                    onChange={(e) => handleChange(index, "age", e.target.value)}
                    required
                  />
                </div>

                <div className="mb-3">
                  <label>Gender</label>

                  <select
                    className="form-select"
                    value={traveller.gender}
                    onChange={(e) =>
                      handleChange(index, "gender", e.target.value)
                    }
                    required
                  >
                    <option value="">Select Gender</option>

                    <option value="Male">Male</option>

                    <option value="Female">Female</option>
                  </select>
                </div>
              </div>
            </div>
          ))}

          <button type="submit" className="btn btn-primary w-100">
            Continue To Payment
          </button>
        </form>
      </div>

      <Footer />
    </>
  );
}

export default TravellerCreate;
