import { useEffect, useState } from "react";
import { toast } from "react-toastify";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import { getMyBookings, cancelBooking } from "../../services/bookingService";

function MyBookings() {
  const [bookings, setBookings] = useState([]);

  useEffect(() => {
    loadBookings();
  }, []);

  const loadBookings = async () => {
    try {
      const data = await getMyBookings();

      setBookings(data);
    } catch (error) {
      console.error(error);
    }
  };

  const handleCancel = async (bookingId) => {
    try {
      await cancelBooking(bookingId);

      toast.success("Booking Cancelled");

      loadBookings();
    } catch (error) {
      toast.error("Cancellation Failed");
    }
  };

  return (
    <>
      <Navbar />

      <div className="container my-5">
        <h2 className="mb-4">My Bookings</h2>

        <div className="row">
          {bookings.map((booking) => (
            <div key={booking.bookingId} className="col-md-6 mb-4">
              <div className="card shadow-sm">
                <div className="card-body">
                  <h5>{booking.packageName}</h5>

                  <p>Booking No : {booking.bookingNo}</p>

                  <p>Travellers : {booking.travellers}</p>

                  <p>Total Amount : ₹{booking.totalAmount}</p>

                  <p>
                    Status : <strong>{booking.status}</strong>
                  </p>

                  {booking.status !== "CANCELLED" && (
                    <button
                      className="btn btn-danger"
                      onClick={() => handleCancel(booking.bookingId)}
                    >
                      Cancel Booking
                    </button>
                  )}
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>

      <Footer />
    </>
  );
}

export default MyBookings;
