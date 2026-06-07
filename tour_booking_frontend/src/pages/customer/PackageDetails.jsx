import { useEffect, useState } from "react";

import { useParams, useNavigate } from "react-router-dom";

import Navbar from "../../components/Navbar";

import Footer from "../../components/Footer";

import { getPackageById } from "../../services/packageService";

import ReviewSection from "../../components/ReviewSection";
function PackageDetails() {
  const { id } = useParams();

  const navigate = useNavigate();

  const [pkg, setPkg] = useState(null);

  useEffect(() => {
    loadPackage();
  }, []);

  const loadPackage = async () => {
    try {
      const data = await getPackageById(id);

      setPkg(data);
    } catch (error) {
      console.error(error);
    }
  };

  if (!pkg) {
    return <div className="text-center mt-5">Loading...</div>;
  }

  return (
    <>
      <Navbar />

      <div className="container my-5">
        <div className="card shadow">
          <div className="card-body">
            <div id="packageCarousel" className="carousel slide mb-4">
              <div className="carousel-inner">
                {pkg.imageUrls?.map((img, index) => (
                  <div
                    key={index}
                    className={`carousel-item ${index === 0 ? "active" : ""}`}
                  >
                    <img
                      src={img}
                      className="d-block w-100"
                      alt="tour"
                      style={{
                        height: "500px",
                        objectFit: "cover",
                        borderRadius: "15px",
                      }}
                    />
                  </div>
                ))}
              </div>

              <button
                className="carousel-control-prev"
                type="button"
                data-bs-target="#packageCarousel"
                data-bs-slide="prev"
              >
                <span className="carousel-control-prev-icon"></span>
              </button>

              <button
                className="carousel-control-next"
                type="button"
                data-bs-target="#packageCarousel"
                data-bs-slide="next"
              >
                <span className="carousel-control-next-icon"></span>
              </button>
            </div>
            <h2>{pkg.packageName}</h2>

            <hr />

            <p>
              <strong>Description:</strong> {pkg.description}
            </p>

            <p>
              <strong>Destination:</strong> {pkg.destinationName}
            </p>

            <p>
              <strong>Duration:</strong> {pkg.durationDays} Days
            </p>

            <p>
              <strong>Price:</strong> ₹{pkg.price}
            </p>

            <p>
              <strong>Available Seats:</strong> {pkg.availableSeats}
            </p>

            <p>
              <strong>Planner:</strong> {pkg.plannerName}
            </p>

            <p>
              <strong>Start Date:</strong> {pkg.startDate}
            </p>

            <p>
              <strong>End Date:</strong> {pkg.endDate}
            </p>

            <button
              className="btn btn-success"
              onClick={() => navigate(`/bookings/create/${pkg.id}`)}
            >
              Book Now
            </button>
            <ReviewSection packageId={pkg.id} />
          </div>
        </div>
      </div>

      <Footer />
    </>
  );
}

export default PackageDetails;
