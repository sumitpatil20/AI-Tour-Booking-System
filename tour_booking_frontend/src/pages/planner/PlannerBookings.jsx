import { useEffect, useState } from "react";

import PlannerNavbar from "../../components/planner/PlannerNavbar";
import Footer from "../../components/Footer";

import { getPlannerBookings } from "../../services/plannerService";

import { FaCalendarCheck, FaUserFriends, FaRupeeSign, FaPhone } from "react-icons/fa";

function PlannerBookings() {
  const [bookings, setBookings] = useState([]);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchBookings();
  }, []);

  const fetchBookings = async () => {
    try {
      const data = await getPlannerBookings();

      setBookings(data);
    } catch (error) {
      console.error(error);
    } finally {
      setLoading(false);
    }
  };

  const getStatusBadge = (status) => {
    switch (status) {
      case "CONFIRMED":
        return "success";

      case "PENDING":
        return "warning";

      case "CANCELLED":
        return "danger";

      default:
        return "secondary";
    }
  };

  return (
    <>
      <PlannerNavbar />

      <div className="container py-5">
        <div className="d-flex justify-content-between align-items-center mb-4">
          <div>
            <h2
              style={{
                color: "var(--primary)",
              }}
            >
              Package Bookings
            </h2>

            <p
              style={{
                color: "var(--text-light)",
              }}
            >
              View bookings made by customers for your packages
            </p>
          </div>
        </div>

        {loading ? (
          <div className="text-center">
            <div className="spinner-border text-primary" />
          </div>
        ) : bookings.length === 0 ? (
          <div className="card shadow-sm border-0 p-5 text-center">
            <h4>No Bookings Found</h4>

            <p>No customer has booked your packages yet.</p>
          </div>
        ) : (
          <div className="row">
            {bookings.map((booking) => (
              <div key={booking.bookingId} className="col-lg-6 mb-4">
                <div
                  className="card h-100 border-0 shadow-sm"
                  style={{
                    borderRadius: "var(--radius)",
                  }}
                >
                  <div className="card-body">
                    <div className="d-flex justify-content-between">
                      <h5
                        style={{
                          color: "var(--primary)",
                        }}
                      >
                        {booking.packageName}
                      </h5>

                      <span
                        className={`badge bg-${getStatusBadge(booking.status)}`}
                      >
                        {booking.status}
                      </span>
                    </div>

                    <hr />

                    <p>
                      <strong>Booking No:</strong> {booking.bookingNo}
                    </p>

                    <p>
                      <FaCalendarCheck
                        className="me-2"
                        color="var(--secondary)"
                      />
                      <strong>Customer:</strong> {booking.customerName}
                    </p>
                    <p>
                      <FaPhone className="me-2" color="var(--secondary)" />

                      <strong>Phone:</strong>{booking.mobile}
                    </p>

                    <p>
                      <FaUserFriends
                        className="me-2"
                        color="var(--secondary)"
                      />
                      <strong>Travellers:</strong> {booking.travellers}
                    </p>

                    <p>
                      <FaRupeeSign className="me-2" color="var(--secondary)" />
                      <strong>Amount:</strong> ₹{booking.totalAmount}
                    </p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>

      <Footer />
    </>
  );
}

export default PlannerBookings;
