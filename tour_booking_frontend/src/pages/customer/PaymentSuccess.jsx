import Navbar from "../../components/Navbar";

import Footer from "../../components/Footer";

function PaymentSuccess() {
  return (
    <>
      <Navbar />

      <div className="container my-5">
        <div className="alert alert-success text-center">
          <h2>Payment Successful</h2>

          <p>Your booking has been confirmed.</p>
        </div>
      </div>

      <Footer />
    </>
  );
}

export default PaymentSuccess;
