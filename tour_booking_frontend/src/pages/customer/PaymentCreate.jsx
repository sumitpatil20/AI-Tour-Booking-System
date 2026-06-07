import { useState } from "react";

import { useParams, useNavigate } from "react-router-dom";

import { toast } from "react-toastify";

import Navbar from "../../components/Navbar";
import Footer from "../../components/Footer";

import { makePayment } from "../../services/paymentService";

function PaymentCreate() {
  const { bookingId } = useParams();

  const navigate = useNavigate();

  const [paymentMode, setPaymentMode] = useState("UPI");

  const handlePayment = async () => {
    const confirmPayment = window.confirm(
      "Are you sure you want to proceed with payment?",
    );

    if (!confirmPayment) return;

    try {
      const paymentData = {
        bookingId: Number(bookingId),

        paymentMode,
      };

      const response = await makePayment(paymentData);

      toast.success("Payment Successfull");

      toast.success("Booking Confirmed Successfully");

      navigate(`/payment-success/${response.paymentId}`);
    } catch (error) {
      console.error(error);

      toast.error(error.response?.data?.message || "Payment Failed");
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
                <h3 className="text-center mb-4">Payment</h3>

                <div className="mb-3">
                  <label>Payment Mode</label>

                  <select
                    className="form-select"
                    value={paymentMode}
                    onChange={(e) => setPaymentMode(e.target.value)}
                  >
                    <option value="UPI">UPI</option>

                    <option value="CARD">CARD</option>

                    <option value="NET_BANKING">NET BANKING</option>
                  </select>
                </div>

                <button
                  className="btn btn-success w-100"
                  onClick={handlePayment}
                >
                  Pay Now
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </>
  );
}

export default PaymentCreate;
