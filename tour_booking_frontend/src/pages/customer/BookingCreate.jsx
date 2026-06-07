import { useState } from "react";
import { useParams, useNavigate } from "react-router-dom";

import { toast } from "react-toastify";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import { createBooking } from "../../services/bookingService";

function BookingCreate() {
  const { packageId } = useParams();

  const navigate = useNavigate();

  const [travellers, setTravellers] = useState(1);

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const bookingData = {
        packageId: Number(packageId),

        travellers: Number(travellers),
      };

      const response = await createBooking(bookingData);
      toast.info("Booking Initiated. Please add traveller details.");
      navigate(`/travellers/add/${response.bookingId}`, {
        state: {
          travellerCount: travellers,
        },
      });
    } catch (error) {
      console.error(error);

      toast.error(
        error.response?.data?.message || "No. of Travellers can not be 0 ",
      );
    }
  };

  return (
    <>
      <Navbar />

      <div className="container my-5">
        <div className="row justify-content-center">
          <div className="col-md-6">
            <div className="card shadow">
              <div className="card-body">
                <h3 className="text-center mb-4">Create Booking</h3>

                <form onSubmit={handleSubmit}>
                  <div className="mb-3">
                    <label className="form-label">Number of Travellers</label>

                    <input
                      type="number"
                      min="1"
                      className="form-control"
                      value={travellers}
                      onChange={(e) => setTravellers(e.target.value)}
                    />
                  </div>

                  <button type="submit" className="btn btn-success w-100">
                    Create Booking
                  </button>
                </form>
              </div>
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </>
  );
}

export default BookingCreate;
